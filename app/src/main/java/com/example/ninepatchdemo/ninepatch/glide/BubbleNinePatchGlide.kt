package com.example.ninepatchdemo.ninepatch.glide

import android.content.Context
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.annotation.MainThread
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.Option
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import java.io.InputStream

/**
 * 将网络原始 .9 图片作为 View 背景加载，普通 PNG 请求不会使用此解码器。
 *
 * 使用示例，messageId 必须在同一条消息的多次绑定期间保持不变：
 * ```
 * BubbleNinePatchGlide.load(view, url, messageId, BubbleNinePatchGlide.ChatArea.NORMAL)
 * BubbleNinePatchGlide.load(keyboardView, url, messageId, BubbleNinePatchGlide.ChatArea.KEYBOARD)
 * ```
 * View 回收、退出房间或不再展示气泡时，在主线程调用：
 * ```
 * BubbleNinePatchGlide.clear(view)
 * ```
 * 退后台时，调用方应先停止新请求并清除所有相关 View 的请求，再按需清理 Glide 内存缓存。
 * 这个工具不监听前后台、不持有消息或 View 列表，也不会改变现有气泡加载逻辑。
 * 不要在消息对象中保存返回的 Drawable；请求清除后其 Bitmap 由 Glide 的资源生命周期管理。
 * View 的 Glide 请求标记由本工具占用；不要在同一 View 上同时用其他 Glide 请求加载图片。
 * clear(view) 会清除该 View 当前的 Glide 请求，应使用专门展示气泡背景的 View。
 */
object BubbleNinePatchGlide {

    /**
     * 同一条消息在不同聊天区域使用不同的内存资源。
     */
    enum class ChatArea {
        NORMAL,
        KEYBOARD
    }

    /**
     * 只参与 Glide 内存键，磁盘原始数据仍按 URL 和资源版本区分。
     */
    private val memoryIdOption: Option<String> =
        Option.memory("com.example.ninepatchdemo.bubble.memory_id")

    /**
     * 屏幕密度影响 .9 解析结果，密度变化时不复用旧的内存资源。
     */
    private val densityOption: Option<Int> =
        Option.memory("com.example.ninepatchdemo.bubble.density")

    /**
     * 仅在首次使用本工具时注册专用解码器。
     */
    private var decoderRegistered = false

    /**
     * 按消息和聊天区域加载气泡背景；调用和 View 操作必须在主线程执行。
     *
     * messageId 在可能同时存在的不同消息间不能重复；同一消息重新绑定时必须保持不变。
     * 如果相同 URL 的服务端内容会更新，应使用带版本的 URL，避免命中旧磁盘文件。
     */
    @JvmStatic
    @MainThread
    fun load(view: View, url: String, messageId: String, chatArea: ChatArea) {
        checkMainThread() // Glide 的 View 请求及背景更新在主线程执行
        require(url.isNotBlank()) // 空地址不能作为有效气泡源
        require(messageId.isNotBlank()) // 避免不同消息意外共用空标识
        val context = view.context.applicationContext // 解码器只保留应用上下文，避免持有页面
        registerDecoder(context) // 只注册本工具专用的资源类型
        val memoryId = "${chatArea.name}:${messageId.length}:$messageId" // 长度与区域共同确定稳定且不冲突的标识
        Glide.with(view)
            .`as`(BubbleNinePatchData::class.java)
            .load(url)
            .set(memoryIdOption, memoryId)
            .set(densityOption, context.resources.displayMetrics.densityDpi)
            .diskCacheStrategy(DiskCacheStrategy.DATA)
            .override(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL)
            .listener(object : RequestListener<BubbleNinePatchData> {
                /**
                 * 记录加载失败原因，便于在 Logcat 中排查网络或图片解析问题。
                 */
                override fun onLoadFailed(e: GlideException?, model: Any?, target: Target<BubbleNinePatchData>, isFirstResource: Boolean): Boolean {
                    Log.e("NinePatchDemo", "气泡加载失败：$memoryId", e) // 输出 Glide 错误信息
                    return false
                }

                /**
                 * 记录 Glide 返回的来源和缓存资源身份，便于观察缓存是否命中。
                 */
                override fun onResourceReady(resource: BubbleNinePatchData, model: Any, target: Target<BubbleNinePatchData>, dataSource: DataSource, isFirstResource: Boolean): Boolean {
                    Log.d("NinePatchDemo", "消息=$memoryId 来源=$dataSource 资源=${System.identityHashCode(resource)} 默认Drawable=${System.identityHashCode(resource.drawable)}") // 对比同一消息和区域的缓存对象
                    return false
                }
            })
            .into(BubbleBackgroundTarget(view)) // 由 View 关联请求，避免消息对象持有已释放的资源
    }

    /**
     * 清除绑定在 View 上的 Glide 请求及该请求设置的气泡背景。
     */
    @JvmStatic
    @MainThread
    fun clear(view: View) {
        checkMainThread() // 清除时需要同步移除 View 背景
        Glide.with(view.context.applicationContext).clear(view) // 通过 View 中的请求找到原请求管理器并释放资源
    }

    /**
     * 向 Glide 注册专用资源类型，避免拦截其他图片请求。
     */
    private fun registerDecoder(context: Context) {
        if (decoderRegistered)
            return
        val glide = Glide.get(context) // 复用本进程 Glide 实例及其 BitmapPool
        glide.registry.append(
            InputStream::class.java,
            BubbleNinePatchData::class.java,
            BubbleNinePatchDecoder(context, glide.bitmapPool)
        ) // 输入流既可来自网络，也可来自 Glide 原始数据磁盘缓存
        decoderRegistered = true // 入口限定主线程，因此无需跨线程重复注册
    }

    /**
     * 防止从后台线程启动或清除 View 请求。
     */
    private fun checkMainThread() {
        check(Looper.myLooper() == Looper.getMainLooper()) // 及时发现调用方的线程错误
    }
}

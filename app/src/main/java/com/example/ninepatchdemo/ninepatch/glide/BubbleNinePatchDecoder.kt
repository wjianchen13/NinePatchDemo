package com.example.ninepatchdemo.ninepatch.glide

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.DisplayMetrics
import com.bumptech.glide.load.Options
import com.bumptech.glide.load.ResourceDecoder
import com.bumptech.glide.load.engine.Resource
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
import com.example.ninepatchdemo.ninepatch.parser.YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz
import java.io.IOException
import java.io.InputStream

/**
 * 在 Glide 解码线程解析原始 .9 图片并创建 Drawable。
 */
internal class BubbleNinePatchDecoder(
    context: Context,
    /**
     * 在资源不再使用且被淘汰后接收最终 Bitmap 的 Glide 内存池。
     */
    private val bitmapPool: BitmapPool
) : ResourceDecoder<InputStream, BubbleNinePatchData> {

    /**
     * 使用应用上下文，避免解码器持有 Activity。
     */
    private val appContext = context.applicationContext

    /**
     * 此解码器仅会匹配显式请求的 BubbleNinePatchData 类型。
     */
    override fun handles(source: InputStream, options: Options): Boolean {
        return true
    }

    /**
     * 解码 Bitmap 后复用项目现有的原始 .9 边框和密度处理逻辑。
     */
    override fun decode(source: InputStream, width: Int, height: Int, options: Options): Resource<BubbleNinePatchData>? {
        val bitmapOptions = BitmapFactory.Options().apply {
            inDensity = DisplayMetrics.DENSITY_XHIGH // 与现有气泡解码时的 BitmapFactory.Options 保持一致
        }
        val sourceBitmap = BitmapFactory.decodeStream(source, null, bitmapOptions) ?: return null // 与现有气泡业务一样先解码源 Bitmap
        var handedOff = false
        var outputBitmap: Bitmap? = null
        try {
            val result = YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz.createNinePatchWithBitmap(appContext.resources, sourceBitmap, null) // 与旧入口共用 .9 解析逻辑并取得最终 Bitmap
            outputBitmap = result.first // 最终 Bitmap 可能是裁剪或缩放后创建的新图
            val resource = BubbleNinePatchResource(BubbleNinePatchData(appContext, result.second, result.first), bitmapPool) // 资源同时持有 Drawable 与其实际 Bitmap
            handedOff = true // 从此只允许 Glide 资源在适当时机释放最终 Bitmap
            return resource
        } catch (exception: RuntimeException) {
            throw IOException("Unable to decode nine-patch image", exception)
        } finally {
            if (!handedOff && outputBitmap != null && outputBitmap !== sourceBitmap)
                outputBitmap.recycle() // 失败时释放尚未交给 Glide 的结果
            if (!handedOff || outputBitmap !== sourceBitmap)
                sourceBitmap.recycle() // 失败或最终图与源图不同时释放未被使用的源 Bitmap
        }
    }
}

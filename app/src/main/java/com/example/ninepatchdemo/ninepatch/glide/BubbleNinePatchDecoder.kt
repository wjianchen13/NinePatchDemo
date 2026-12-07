package com.example.ninepatchdemo.ninepatch.glide

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.DisplayMetrics
import com.bumptech.glide.load.Options
import com.bumptech.glide.load.ResourceDecoder
import com.bumptech.glide.load.engine.Resource
import com.example.ninepatchdemo.ninepatch.parser.YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz
import java.io.IOException
import java.io.InputStream

/**
 * 在 Glide 解码线程解析原始 .9 图片并创建 Drawable。
 */
internal class BubbleNinePatchDecoder(context: Context) : ResourceDecoder<InputStream, BubbleNinePatchData> {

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
            val result = YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz.createNinePatchWithBitmap(appContext.resources, sourceBitmap, null) // 与现有入口共用解析过程，并取得最终 Bitmap
            outputBitmap = result.first // 最终图可能与源图是同一实例
            val resource = BubbleNinePatchResource(BubbleNinePatchData(appContext, result.second, result.first)) // 资源持有 Drawable 和它使用的 Bitmap
            handedOff = true // 最终 Bitmap 从此交由 Glide 资源管理
            return resource
        } catch (exception: RuntimeException) {
            throw IOException("Unable to decode nine-patch image", exception)
        } finally {
            if (!handedOff && outputBitmap != null && outputBitmap !== sourceBitmap)
                outputBitmap.recycle() // 解析失败时释放未交给 Glide 的结果
            if (!handedOff || outputBitmap !== sourceBitmap)
                sourceBitmap.recycle() // 失败或最终图与源图不同时释放源图
        }
    }
}

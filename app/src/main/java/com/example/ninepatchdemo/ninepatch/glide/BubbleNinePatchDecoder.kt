package com.example.ninepatchdemo.ninepatch.glide

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.DisplayMetrics
import com.bumptech.glide.load.Options
import com.bumptech.glide.load.ResourceDecoder
import com.bumptech.glide.load.engine.Resource
import com.example.ninepatchdemo.ninepatch.parser.YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz
import com.example.ninepatchdemo.ninepatch.parser.YwrlmNinePatZeipxxchChunkCfwhcry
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
        var rawNinePatch = false
        try {
            rawNinePatch = YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz.wyzxafDetermineFidoywBitmapType(sourceBitmap) ==
                YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz.IMAGEE_RAW_FORMATT_NINE_PATCH_KINDD // 判断源 Bitmap 是否会被原有解析器裁剪
            val drawable = YwrlmNinePatZeipxxchChunkCfwhcry.create9PatchDrawable(appContext, sourceBitmap, null)
                ?: throw IOException("Unable to create nine-patch drawable") // 使用现有气泡业务调用的 Bitmap 重载
            val estimatedSize = estimateBitmapBytes(sourceBitmap, drawable.intrinsicWidth, drawable.intrinsicHeight, rawNinePatch) // 原入口不暴露处理后的 Bitmap，近似估算内存占用
            val resource = BubbleNinePatchResource(BubbleNinePatchData(appContext, drawable, estimatedSize))
            handedOff = true // Drawable 持有的 Bitmap 交给 Glide 资源管理
            return resource
        } catch (exception: RuntimeException) {
            throw IOException("Unable to decode nine-patch image", exception)
        } finally {
            if (!handedOff || rawNinePatch)
                sourceBitmap.recycle() // 失败时或原始 .9 已裁剪成新 Bitmap 后，源图不再被 Drawable 持有
        }
    }

    /**
     * 现有 Drawable 创建入口不返回最终 Bitmap，使用图像尺寸近似估算缓存占用。
     */
    private fun estimateBitmapBytes(source: Bitmap, width: Int, height: Int, rawNinePatch: Boolean): Int {
        val sourceBytes = source.allocationByteCount // 未裁剪的图片直接使用源 Bitmap 的实际字节数
        if (!rawNinePatch || width <= 0 || height <= 0)
            return sourceBytes
        val pixels = width.toLong() * height.toLong() // 原始 .9 处理后使用目标密度对应的图片尺寸
        val bytesPerPixel = when (source.config) {
            Bitmap.Config.RGBA_F16 -> 8L // 宽色域 Bitmap 按每像素八字节估算
            else -> 4L // 其他格式至少按每像素四字节估算
        }
        if (pixels > Int.MAX_VALUE.toLong() / bytesPerPixel)
            return Int.MAX_VALUE // 避免计算结果溢出导致 Glide 低估内存
        return maxOf(sourceBytes, (pixels * bytesPerPixel).toInt()) // 至少计入源图大小，实际分配仍可能有差异
    }
}

package com.example.ninepatchdemo.ninepatch.glide

import com.bumptech.glide.load.engine.Resource

/**
 * 将 Bitmap 内存估算值交给 Glide，用于计算内存缓存占用。
 */
internal class BubbleNinePatchResource(
    /**
     * 由 Glide 管理生命周期的气泡资源。
     */
    private val data: BubbleNinePatchData
) : Resource<BubbleNinePatchData> {

    /**
     * 告诉 Glide 当前资源的类型。
     */
    override fun getResourceClass(): Class<BubbleNinePatchData> {
        return BubbleNinePatchData::class.java
    }

    /**
     * 每次返回同一份资源，以便内存命中时复用默认 Drawable。
     */
    override fun get(): BubbleNinePatchData {
        return data
    }

    /**
     * 按估算字节数计入 Glide 内存缓存。
     */
    override fun getSize(): Int {
        return data.bitmapSizeBytes
    }

    /**
     * 缓存淘汰后不主动 recycle，避免视图渲染线程仍引用 Bitmap 时发生异常。
     */
    override fun recycle() {
        Unit // Bitmap 不再被引用时由系统回收，避免手动回收或放入池后被提前复用
    }
}

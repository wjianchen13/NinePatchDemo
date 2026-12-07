package com.example.ninepatchdemo.ninepatch.glide

import com.bumptech.glide.load.engine.Resource
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 管理 Drawable 所持有的最终 Bitmap，并在 Glide 释放资源后交还 BitmapPool。
 */
internal class BubbleNinePatchResource(
    /**
     * 由 Glide 管理生命周期的气泡资源。
     */
    private val data: BubbleNinePatchData,
    /**
     * Glide 使用的 BitmapPool，在资源完全释放后接收 Bitmap。
     */
    private val bitmapPool: BitmapPool
) : Resource<BubbleNinePatchData> {

    /**
     * 避免异常情况下把同一个 Bitmap 重复放入池中。
     */
    private val recycled = AtomicBoolean(false)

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
     * 按最终 Bitmap 的实际分配字节数计入 Glide 内存缓存。
     */
    override fun getSize(): Int {
        return data.bitmap.allocationByteCount
    }

    /**
     * Glide 确认资源不再使用并移出缓存后，将最终 Bitmap 交还 BitmapPool。
     */
    override fun recycle() {
        if (recycled.compareAndSet(false, true))
            bitmapPool.put(data.bitmap) // 由 Glide BitmapPool 判断是否可复用，不能接收时按池的规则处理
    }
}

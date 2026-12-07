package com.example.ninepatchdemo.ninepatch.glide

import com.bumptech.glide.load.engine.Resource
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 管理 Drawable 对应的最终 Bitmap，并在 Glide 释放资源时主动回收。
 */
internal class BubbleNinePatchResource(
    /**
     * 由 Glide 管理生命周期的气泡资源。
     */
    private val data: BubbleNinePatchData
) : Resource<BubbleNinePatchData> {

    /**
     * 防止资源释放回调重复执行时再次回收 Bitmap。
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
     * 按最终 Bitmap 实际分配的字节数计入 Glide 内存缓存。
     */
    override fun getSize(): Int {
        return data.bitmap.allocationByteCount
    }

    /**
     * Glide 释放资源时主动回收 Bitmap；调用方不得在清除请求后继续使用 Drawable。
     */
    override fun recycle() {
        if (recycled.compareAndSet(false, true) && !data.bitmap.isRecycled)
            data.bitmap.recycle() // 不加入 BitmapPool，直接释放该资源持有的像素数据
    }
}

package com.example.ninepatchdemo.ninepatch.glide

import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.NinePatchDrawable
import android.view.View
import java.lang.ref.WeakReference

/**
 * 保存一份 Glide 管理的气泡图片，以及默认可复用的 Drawable。
 */
internal class BubbleNinePatchData(
    /**
     * 创建并发显示所需 Drawable 的应用上下文。
     */
    private val context: Context,
    /**
     * 此资源默认使用并可在内存命中时复用的 Drawable。
     */
    val drawable: NinePatchDrawable,
    /**
     * 默认及并发 Drawable 共用的最终 Bitmap，由 Glide 资源负责释放。
     */
    val bitmap: Bitmap
) {

    /**
     * 默认 Drawable 正在使用的 View；弱引用避免内存缓存持有页面。
     */
    private var owner: WeakReference<View>? = null

    /**
     * 同一资源同时被多个 View 请求时，为其他 View 创建独立 Drawable。
     */
    fun acquire(view: View): NinePatchDrawable {
        val currentOwner = owner?.get() // 默认 Drawable 只能同时由一个 View 使用
        if (currentOwner == null || currentOwner === view) {
            owner = WeakReference(view) // 后续相同资源可以继续复用默认 Drawable
            return drawable
        }
        val state = requireNotNull(drawable.constantState) // 使用已有 Drawable 的状态创建独立实例
        return state.newDrawable(context.resources).mutate() as NinePatchDrawable // 并发显示时只新建 Drawable，共用此资源持有的 Bitmap
    }

    /**
     * View 清除请求时解除对默认 Drawable 的占用。
     */
    fun release(view: View, displayed: NinePatchDrawable?) {
        if (displayed === drawable && owner?.get() === view)
            owner = null // 只有默认 Drawable 的当前持有者可以释放占用
    }
}

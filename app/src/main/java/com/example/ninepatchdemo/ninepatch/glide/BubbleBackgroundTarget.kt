package com.example.ninepatchdemo.ninepatch.glide

import android.graphics.drawable.Drawable
import android.graphics.drawable.NinePatchDrawable
import android.util.Log
import android.view.View
import com.bumptech.glide.request.target.CustomViewTarget
import com.bumptech.glide.request.transition.Transition

/**
 * 把 Glide 资源绑定到 View 背景，并在请求清除时解除引用。
 */
internal class BubbleBackgroundTarget(view: View) : CustomViewTarget<View, BubbleNinePatchData>(view) {

    /**
     * 当前请求持有的 Glide 资源，清除请求时必须释放。
     */
    private var data: BubbleNinePatchData? = null

    /**
     * 当前请求设置给 View 的 Drawable，用于避免清除其他代码设置的背景。
     */
    private var displayed: NinePatchDrawable? = null

    /**
     * 解码完成后在主线程设置背景。
     */
    override fun onResourceReady(resource: BubbleNinePatchData, transition: Transition<in BubbleNinePatchData>?) {
        removeBackground() // 同一个 Target 再次收到资源时先解除旧引用
        val next = resource.acquire(view) // 正在被其他 View 使用时创建独立 Drawable
        data = resource // 在 Glide 请求有效期间持有资源
        displayed = next // 清除时只移除本次设置的背景
        view.background = next // 仅在主线程操作 View
        Log.d("NinePatchDemo", "设置背景 Drawable=${System.identityHashCode(next)}") // 对比各次绑定实际显示的 Drawable
    }

    /**
     * 加载失败时保持调用方当前的非气泡背景。
     */
    override fun onLoadFailed(errorDrawable: Drawable?) {
        removeBackground() // 避免失败后继续保留本请求的旧气泡
    }

    /**
     * Glide 释放资源前移除背景并解除引用。
     */
    override fun onResourceCleared(placeholder: Drawable?) {
        removeBackground() // 必须在 Glide 回收资源前结束 View 对 Drawable 的使用
    }

    /**
     * 只清除当前 Target 设置的背景，不覆盖其他代码后来设置的背景。
     */
    private fun removeBackground() {
        val previous = displayed
        if (previous != null && view.background === previous)
            view.background = null // 先解除 View 对 Drawable 的持有
        data?.release(view, previous) // 再释放默认 Drawable 的使用权
        displayed = null // 不在请求结束后保留 Glide 资源
        data = null // 清除 Target 对资源的引用
    }
}

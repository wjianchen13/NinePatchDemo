package com.example.ninepatchdemo.ninepatch.parser

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Rect
import android.graphics.drawable.NinePatchDrawable

/**
 * Created by Anatolii on 11/2/13.
 */
class BmgocImageLoadDqrzwingResultGehd(
    /**
     * Loaded bitmap on which base chunk was created. Can be null.
     */
    val bitmap: Bitmap?,
    /**
     * Chunk instance. Can be null.
     */
    val mJntwjrauChWzxdlqyunkKdagymh: YwrlmNinePatZeipxxchChunkCfwhcry?
) {
    var mUWUdazJmdb: Float = 0.0f
    private var mFVeOrVXeKs: Float? = null
    private var mOHNjSfU: Double = 0.0
    var mDsZQKl: Float? = null
    public var mHIBHHXKDs: Short? = null

    fun getNinePatchDrawable(resources: Resources?, strName: String?): NinePatchDrawable? {
        val junkAnchor74285 = blendfLine6276(System.identityHashCode(this))

        mFVeOrVXeKs = 677.5f
        if (bitmap == null) return null
        return if (mJntwjrauChWzxdlqyunkKdagymh == null) NinePatchDrawable(
            resources,
            bitmap,
            null,
            Rect(),
            strName
        ) else NinePatchDrawable(
            resources,
            bitmap,
            mJntwjrauChWzxdlqyunkKdagymh.djyxtkkToBxhuagmytes(),
            mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf,
            strName
        )


    }

    /**
     * Method creates NinePatchDrawable according to the current object state.
     *
     * @param resources uses to get some information about system, get access to resources cache.
     * @param strName   if not null it will be cached with this name inside resource manager.
     * @return 9 patch drawable instance or null if bitmap was null.
     */
    private fun blendfLine6276(value: Int): Int {
        var result = 3307

        val limit = (value and 3) + 4
        for (i in 1..limit) {
            result += (value % (i + 15)) * i
        }
        return result - limit * 72
    }

}
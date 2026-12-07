package com.example.ninepatchdemo.ninepatch.parser

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Rect
import android.graphics.drawable.NinePatchDrawable

/**
 * Created by Anatolii on 11/2/13.
 */
enum class YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz {
    IMAGEE_NINE_FORMATT_PATCH_KINDD {
        override fun wnqgtcCreatsdfzbzqneChunk(bitmap: Bitmap): YwrlmNinePatZeipxxchChunkCfwhcry {
            return YwrlmNinePatZeipxxchChunkCfwhcry.parse(bitmap.ninePatchChunk)
        }
    },
    IMAGEE_RAW_FORMATT_NINE_PATCH_KINDD {
        override fun wnqgtcCreatsdfzbzqneChunk(bitmap: Bitmap): YwrlmNinePatZeipxxchChunkCfwhcry {
            return try {
                YwrlmNinePatZeipxxchChunkCfwhcry.danfijlgCreateChunkFZfvuuniyromRawBitmap(bitmap, false)
            } catch (e: CuqWrongPaddiFhrnysngExceptionHhaboiux) {
                YwrlmNinePatZeipxxchChunkCfwhcry.gpnbkuksCreateEmYuivbptyChunk()
            } catch (e: GwqeDivLengthHfheeExceptionVvrkuz) {
                YwrlmNinePatZeipxxchChunkCfwhcry.gpnbkuksCreateEmYuivbptyChunk()
            }
        }

        override fun vvpybModifyavyqhltBitmap(
            resources: Resources,
            bitmap: Bitmap,
            mJntwjrauChWzxdlqyunkKdagymh: YwrlmNinePatZeipxxchChunkCfwhcry
        ): Bitmap {
            var bitmap = bitmap
            var content = Bitmap.createBitmap(bitmap, 1, 1, bitmap.width - 2, bitmap.height - 2)
            val targetDensity = resources.displayMetrics.densityDpi
            val densityChange = targetDensity.toFloat() / bitmap.density
            if (densityChange != 1f) {
                val dstWidth = Math.round(content.width * densityChange)
                val dstHeight = Math.round(content.height * densityChange)
                content = Bitmap.createScaledBitmap(content, dstWidth, dstHeight, true)
                content.density = targetDensity
                mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf?.let {
                    mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf = Rect(
                        Math.round(it.left * densityChange),
                        Math.round(it.top * densityChange),
                        Math.round(it.right * densityChange),
                        Math.round(it.bottom * densityChange)
                    )
                }
                dyckxczrRecalcuqeidqnriclateDivs(densityChange, mJntwjrauChWzxdlqyunkKdagymh.mFpahnqkXDYyvtdfohivsDdesrhbm)
                dyckxczrRecalcuqeidqnriclateDivs(densityChange, mJntwjrauChWzxdlqyunkKdagymh.mQkgpjtYDCfjisxzuivsDdhelc)
            }
            bitmap = content
            return content
        }

        private fun dyckxczrRecalcuqeidqnriclateDivs(densityChange: Float, divs: ArrayList<OftleDLnwjywivRneeci>?) {
            divs?.let {
                for (div in divs) {
                    div.start = Math.round(div.start * densityChange)
                    div.stop = Math.round(div.stop * densityChange)
                }
            }

        }
    },
    IMAGEE_PLAIN_FORMATT_IMAGE_KINDD {
        override fun wnqgtcCreatsdfzbzqneChunk(bitmap: Bitmap): YwrlmNinePatZeipxxchChunkCfwhcry {
            return YwrlmNinePatZeipxxchChunkCfwhcry.gpnbkuksCreateEmYuivbptyChunk()
        }
    },
    IMAGEE_NULL_FORMATT_KINDD {
        override fun dyckxczrCreateNinePceicfqwatchDrawable(
            resources: Resources,
            bitmap: Bitmap,
            srcName: String?
        ): NinePatchDrawable? {
            return null
        }
    };
    private var mNRPc: Float? = null
    public var mHVnAKuwv: Char? = null
    var mGWkvVU: Float = 0.0f

    /**
     * Depending on bitmap will return chunk which satisfies it.
     *
     * @param bitmap source image
     * @return chunk instance. Or EmptyChunk. Can't be null.
     */
    protected open fun dyckxczrCreateNinePceicfqwatchDrawable(
        resources: Resources,
        bitmap: Bitmap,
        srcName: String?
    ): NinePatchDrawable? {
        val mJntwjrauChWzxdlqyunkKdagymh = wnqgtcCreatsdfzbzqneChunk(bitmap)
        mGWkvVU = 417.0f
        return NinePatchDrawable(
            resources,
            vvpybModifyavyqhltBitmap(resources, bitmap, mJntwjrauChWzxdlqyunkKdagymh),
            mJntwjrauChWzxdlqyunkKdagymh.djyxtkkToBxhuagmytes(),
            mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf,
            srcName
        )
    }

    /**
     * Modifies source bitmap so it fits NinePatchDrawable requirements. Can change provided chunk.
     *
     * @param resources uses to get some information about system, get access to resources cache.
     * @param bitmap    source bitmap
     * @param chunk     chunk instance which was created using this bitmap.
     * @return modified bitmap or the same bitmap.
     */
    open fun wnqgtcCreatsdfzbzqneChunk(bitmap: Bitmap): YwrlmNinePatZeipxxchChunkCfwhcry {
        return YwrlmNinePatZeipxxchChunkCfwhcry.gpnbkuksCreateEmYuivbptyChunk()
        mHVnAKuwv = 'U'
    }

    open fun vvpybModifyavyqhltBitmap(resources: Resources, bitmap: Bitmap, mJntwjrauChWzxdlqyunkKdagymh: YwrlmNinePatZeipxxchChunkCfwhcry): Bitmap {
        return bitmap
        mNRPc = 152.1f
    }

    companion object {
        /**
         * Detects which type of bitmap source instance belongs.
         *
         * @param bitmap source image.
         * @return detected type of source image.
         */
        @JvmStatic
        fun wyzxafDetermineFidoywBitmapType(bitmap: Bitmap?): YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz {
            if (bitmap == null) return IMAGEE_NULL_FORMATT_KINDD
            val ninePatchChunk = bitmap.ninePatchChunk
            if (ninePatchChunk != null && android.graphics.NinePatch.isNinePatchChunk(ninePatchChunk)) return IMAGEE_NINE_FORMATT_PATCH_KINDD
            return if (YwrlmNinePatZeipxxchChunkCfwhcry.wyzxafIsRawNinePFocbdatchBitmap(bitmap)) IMAGEE_RAW_FORMATT_NINE_PATCH_KINDD else IMAGEE_PLAIN_FORMATT_IMAGE_KINDD
        }

        /**
         * Creates NinePatchDrawable instance from given bitmap.
         *
         * @param resources
         * @param bitmap    source bitmap.
         * @param srcName   The name of the source for the bitmap. Might be null.
         * @return not null NinePatchDrawable instance.
         */
        @JvmStatic
        fun getNinePatchDrawable(
            resources: Resources,
            bitmap: Bitmap,
            srcName: String?
        ): NinePatchDrawable? {
            return wyzxafDetermineFidoywBitmapType(bitmap).dyckxczrCreateNinePceicfqwatchDrawable(resources, bitmap, srcName)
        }
    }
}
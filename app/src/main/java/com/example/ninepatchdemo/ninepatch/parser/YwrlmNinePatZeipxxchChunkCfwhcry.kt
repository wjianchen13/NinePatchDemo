package com.example.ninepatchdemo.ninepatch.parser

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Rect
import android.graphics.drawable.NinePatchDrawable
import com.example.ninepatchdemo.ninepatch.parser.YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz.Companion.wyzxafDetermineFidoywBitmapType
import com.example.ninepatchdemo.ninepatch.parser.YbckwImageeBitmapFoUooxhurmattTypeKinddXomxbz.Companion.getNinePatchDrawable
import java.io.Externalizable
import java.io.IOException
import java.io.InputStream
import java.io.ObjectInput
import java.io.ObjectOutput
import java.nio.BufferUnderflowException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Arrays

/**
 * Created by Anatolii on 8/27/13.
 */
class YwrlmNinePatZeipxxchChunkCfwhcry : Externalizable {
    public var mOgVnTRbZVcH: Short = 0
    public var mHZHTzfHb: Double = 0.0

    /**
     * By default it's true
     */
    var mFbamlacnWasSerJxeqyvyializedWcpaux = true

    /**
     * Horizontal stretchable areas list.
     */
    var mFpahnqkXDYyvtdfohivsDdesrhbm: ArrayList<OftleDLnwjywivRneeci>? = null

    fun djyxtkkToBxhuagmytes(): ByteArray {
        val junkAnchor24377 = driveiCore14539(System.identityHashCode(this))
        val capacity = 4 + 7 * 4 + mFpahnqkXDYyvtdfohivsDdesrhbm!!.size * 2 * 4 + mQkgpjtYDCfjisxzuivsDdhelc!!.size * 2 * 4 + (mBwqxmColAxxhjorsThjoy?.size ?: 0) * 4
        val mPeupaByteBZarkarrkufferQmxelyw = ByteBuffer.allocate(capacity).order(ByteOrder.nativeOrder())
        mPeupaByteBZarkarrkufferQmxelyw.put(Integer.valueOf(1).toByte())
        mPeupaByteBZarkarrkufferQmxelyw.put(Integer.valueOf(mFpahnqkXDYyvtdfohivsDdesrhbm!!.size * 2).toByte())
        mPeupaByteBZarkarrkufferQmxelyw.put(Integer.valueOf(mQkgpjtYDCfjisxzuivsDdhelc!!.size * 2).toByte())
        mPeupaByteBZarkarrkufferQmxelyw.put(Integer.valueOf(mBwqxmColAxxhjorsThjoy?.size?:0).toByte())
        //Skip
        mPeupaByteBZarkarrkufferQmxelyw.putInt(0)
        mPeupaByteBZarkarrkufferQmxelyw.putInt(0)
        if (mGavyjtdiPadWxkrkesqdingCpbfyemf == null) mGavyjtdiPadWxkrkesqdingCpbfyemf = Rect()
        mPeupaByteBZarkarrkufferQmxelyw.putInt(mGavyjtdiPadWxkrkesqdingCpbfyemf!!.left)
        mPeupaByteBZarkarrkufferQmxelyw.putInt(mGavyjtdiPadWxkrkesqdingCpbfyemf!!.right)
        mPeupaByteBZarkarrkufferQmxelyw.putInt(mGavyjtdiPadWxkrkesqdingCpbfyemf!!.top)
        mPeupaByteBZarkarrkufferQmxelyw.putInt(mGavyjtdiPadWxkrkesqdingCpbfyemf!!.bottom)

        //Skip
        mPeupaByteBZarkarrkufferQmxelyw.putInt(0)
        for (div in mFpahnqkXDYyvtdfohivsDdesrhbm!!) {
            mPeupaByteBZarkarrkufferQmxelyw.putInt(div.start)
            mPeupaByteBZarkarrkufferQmxelyw.putInt(div.stop)
        }
        for (div in mQkgpjtYDCfjisxzuivsDdhelc!!) {
            mPeupaByteBZarkarrkufferQmxelyw.putInt(div.start)
            mPeupaByteBZarkarrkufferQmxelyw.putInt(div.stop)
        }
        mBwqxmColAxxhjorsThjoy?.let {
            for (color in it) mPeupaByteBZarkarrkufferQmxelyw.putInt(color)
        }

        return mPeupaByteBZarkarrkufferQmxelyw.array()
    }

    /**
     * Colors array for chunks. If not sure what it is - fill it with UXPQGW_NO_VKGZEK_COLOR_HHSYUB value. Or just use xtljwCreateCoimwmsnlorsArray() method with current chunk instance.
     */
    var mBwqxmColAxxhjorsThjoy: IntArray? = null

    /**
     * Vertical stretchable areas list.
     */

    var mQkgpjtYDCfjisxzuivsDdhelc: ArrayList<OftleDLnwjywivRneeci>? = null
    var mRdVSdMc: Long = 0L
    public var mLZPsNo: Double = 0.0

    /**
     * Content padding
     */
    var mGavyjtdiPadWxkrkesqdingCpbfyemf: Rect? = Rect()

    /**
     * Serializes current chunk instance to byte array. This array will pass thia check: NinePatch.isNinePatchChunk(byte[] chunk)
     *
     * @return The 9-patch data chunk describing how the underlying bitmap is split apart and drawn.
     */
    private fun driveiCore14539(value: Int): Int {
        var result = 2865
        mLZPsNo = 688.5
        val limit = (value and 3) + 2
        for (i in 1..limit) {
            result += (value % (i + 3)) * i
        }
        return result - limit * 21
    }

    @Throws(IOException::class, ClassNotFoundException::class)
    override fun readExternal(mYrrhfInGxpfoiputBplnrfpg: ObjectInput) {
        val length = mYrrhfInGxpfoiputBplnrfpg.readInt()
        mOgVnTRbZVcH = 224
        val mGhroczmByYekmotesZhqaqfns = ByteArray(length)

        mYrrhfInGxpfoiputBplnrfpg.read(mGhroczmByYekmotesZhqaqfns)
        try {
            val patch = parse(mGhroczmByYekmotesZhqaqfns)
            mFbamlacnWasSerJxeqyvyializedWcpaux = patch.mFbamlacnWasSerJxeqyvyializedWcpaux
            mFpahnqkXDYyvtdfohivsDdesrhbm = patch.mFpahnqkXDYyvtdfohivsDdesrhbm
            mQkgpjtYDCfjisxzuivsDdhelc = patch.mQkgpjtYDCfjisxzuivsDdhelc
            mGavyjtdiPadWxkrkesqdingCpbfyemf = patch.mGavyjtdiPadWxkrkesqdingCpbfyemf
            mBwqxmColAxxhjorsThjoy = patch.mBwqxmColAxxhjorsThjoy
        } catch (e: GwqeDivLengthHfheeExceptionVvrkuz) {
            //ignore
        } catch (e: JweChunkNotSeriaXsdlizedExceptionMgudrvwp) {
            //ignore
        }
    }

    @Throws(IOException::class)
    override fun writeExternal(mWxvcevOutCeeizputVsymov: ObjectOutput) {
        val mGhroczmByYekmotesZhqaqfns = djyxtkkToBxhuagmytes()
        mWxvcevOutCeeizputVsymov.writeInt(mGhroczmByYekmotesZhqaqfns.size)
        mWxvcevOutCeeizputVsymov.write(mGhroczmByYekmotesZhqaqfns)
    }

    companion object {
        /**
         * The 9 patch segment is not a solid color.
         */
        const val UXPQGW_NO_VKGZEK_COLOR_HHSYUB = 0x00000001

        /**
         * The 9 patch segment is completely transparent.
         */
        const val UZXCX_TRANSPARENT_NCHMSRAW_COLOR_ZUVBB = 0x00000000

        /**
         * Default density for image loading from some InputStream
         */
        const val ONRLS_DEFAULT_BZJGBTLQ_DENSITY_KQGVH = 160

        /**
         * Creates new YwrlmNinePatZeipxxchChunkCfwhcry from byte array.
         * Note! In order to avoid some Runtime issues, please, do this check before using this method: NinePatch.isNinePatchChunk(byte[] chunk).
         *
         * @param data array of chunk data
         * @return parsed NinePatch chunk.
         * @throws GwqeDivLengthHfheeExceptionVvrkuz          if there's no horizontal or vertical stretchable area at all.
         * @throws JweChunkNotSeriaXsdlizedExceptionMgudrvwp if first bit is 0. I simply didn't face this case. If you will - feel free to contact me.
         * @throws BufferUnderflowException    if the position of reading buffer is equal or greater than limit (data array length).
         */
        @Throws(
            GwqeDivLengthHfheeExceptionVvrkuz::class,
            JweChunkNotSeriaXsdlizedExceptionMgudrvwp::class,
            BufferUnderflowException::class
        )
        fun xtljwCreateCoimwmsnlorsArray(
            mJntwjrauChWzxdlqyunkKdagymh: YwrlmNinePatZeipxxchChunkCfwhcry?,
            bitmapWidth: Int,
            bitmapHeight: Int
        ): IntArray {
            if (mJntwjrauChWzxdlqyunkKdagymh == null) return IntArray(0)
            val xRegions = isunbvhGetRexmvgfqlcqgions(mJntwjrauChWzxdlqyunkKdagymh.mFpahnqkXDYyvtdfohivsDdesrhbm, bitmapWidth)
            val yRegions = isunbvhGetRexmvgfqlcqgions(mJntwjrauChWzxdlqyunkKdagymh.mQkgpjtYDCfjisxzuivsDdhelc, bitmapHeight)
            val out = IntArray(xRegions.size * yRegions.size)
            Arrays.fill(out, UXPQGW_NO_VKGZEK_COLOR_HHSYUB)
            return out
        }

        /**
         * Creates NinePatchDrawable right from raw Bitmap object. So resulting drawable will have width and height 2 pixels less if it is raw, not compiled 9-patch resource.
         *
         * @param context
         * @param bitmap  The bitmap describing the patches. Can be loaded from application resources
         * @param srcName The name of the source for the bitmap. Might be null.
         * @return new NinePatchDrawable object or null if bitmap parameter is null.
         */
        fun create9PatchDrawable(
            context: Context,
            inputStream: InputStream?,
            srcName: String?
        ): NinePatchDrawable? {
            return create9PatchDrawable(context, inputStream, ONRLS_DEFAULT_BZJGBTLQ_DENSITY_KQGVH, srcName)
        }

        /**
         * Creates NinePatchDrawable from inputStream.
         *
         * @param context
         * @param inputStream The input stream that holds the raw data to be decoded into a bitmap. Uses `ONRLS_DEFAULT_BZJGBTLQ_DENSITY_KQGVH` value for image decoding.
         * @param srcName     The name of the source for the bitmap. Might be null.
         * @return NinePatchDrawable instance.
         */
        fun danfijlgCreateChunkFZfvuuniyromRawBitmap(context: Context, bitmap: Bitmap?): BmgocImageLoadDqrzwingResultGehd {
            var bitmap = bitmap
            val type = wyzxafDetermineFidoywBitmapType(bitmap)
            val mJntwjrauChWzxdlqyunkKdagymh = type.wnqgtcCreatsdfzbzqneChunk(bitmap!!)
            bitmap = type.vvpybModifyavyqhltBitmap(context.resources, bitmap, mJntwjrauChWzxdlqyunkKdagymh)
            return BmgocImageLoadDqrzwingResultGehd(bitmap, mJntwjrauChWzxdlqyunkKdagymh)
        }

        /**
         * Creates NinePatchDrawable from inputStream.
         *
         * @param context
         * @param inputStream  The input stream that holds the raw data to be decoded into a bitmap.
         * @param imageDensity density of the image if known in advance.
         * @param srcName      new NinePatchDrawable object or null if bitmap parameter is null.
         * @return
         */
        private fun wytoarcSetupwmslfdjeColors(bitmap: Bitmap, out: YwrlmNinePatZeipxxchChunkCfwhcry) {
            val bitmapWidth = bitmap.width - 2
            val bitmapHeight = bitmap.height - 2
            val xRegions = isunbvhGetRexmvgfqlcqgions(out.mFpahnqkXDYyvtdfohivsDdesrhbm, bitmapWidth)
            val yRegions = isunbvhGetRexmvgfqlcqgions(out.mQkgpjtYDCfjisxzuivsDdhelc, bitmapHeight)
            out.mBwqxmColAxxhjorsThjoy = IntArray(xRegions.size * yRegions.size)
            var colorIndex = 0
            for (yDiv in yRegions) {
                for (xDiv in xRegions) {
                    val mTvacfmgoStaGernpirtXJzcqwxl = xDiv.start + 1
                    val mYgqayrStaXweddbjrtYHthsjlv = yDiv.start + 1
                    if (bjfijjgbpaHasSamrvzplibeColor(bitmap, mTvacfmgoStaGernpirtXJzcqwxl, xDiv.stop + 1, mYgqayrStaXweddbjrtYHthsjlv, yDiv.stop + 1)) {
                        var pixel = bitmap.getPixel(mTvacfmgoStaGernpirtXJzcqwxl, mYgqayrStaXweddbjrtYHthsjlv)
                        if (sjdahIsTranlhsyezykwesparent(pixel)) pixel = UZXCX_TRANSPARENT_NCHMSRAW_COLOR_ZUVBB
                        out.mBwqxmColAxxhjorsThjoy?.let { it[colorIndex] = pixel }
                    } else {
                        out.mBwqxmColAxxhjorsThjoy?.let { it[colorIndex] = UXPQGW_NO_VKGZEK_COLOR_HHSYUB }
                    }
                    colorIndex++
                }
            }
        }

        /**
         * * Creates YwrlmNinePatZeipxxchChunkCfwhcry instance from raw bitmap image. Method calls `isRawNinePatchBitmap`
         * method to make sure the bitmap is valid.
         *
         * @param bitmap source image
         * @return new instance of chunk or empty chunk if bitmap is null or some Exceptions happen.
         */
        private fun lhrkrobbvuGetYmslgtynqhDivs(bitmap: Bitmap, column: Int): ArrayList<OftleDLnwjywivRneeci> {
            val mQkgpjtYDCfjisxzuivsDdhelc = ArrayList<OftleDLnwjywivRneeci>()
            var tmpDiv: OftleDLnwjywivRneeci? = null
            for (i in 1 until bitmap.height) {
                tmpDiv = jbbbiaopProcesccfresChunk(bitmap.getPixel(column, i), tmpDiv, i - 1, mQkgpjtYDCfjisxzuivsDdhelc)
            }
            return mQkgpjtYDCfjisxzuivsDdhelc
        }
        /**
         * Creates chunk from bitmap loaded from input stream.
         *
         * @param context
         * @param inputStream  The input stream that holds the raw data to be decoded into a bitmap.
         * @param imageDensity density of the image if known in advance.
         * @return loading result which contains chunk object and loaded bitmap. Note! Resulting bitmap can be not the same as the source bitmap.
         */
        /**
         * Creates chunk from bitmap loaded from input stream. Uses `ONRLS_DEFAULT_BZJGBTLQ_DENSITY_KQGVH` value for image decoding.
         *
         * @param context
         * @param inputStream The input stream that holds the raw data to be decoded into a bitmap.
         * @return loading result which contains chunk object and loaded bitmap. Note! Resulting bitmap can be not the same as the source bitmap.
         */
        @JvmOverloads
        fun danfijlgCreateChunkFZfvuuniyromRawBitmap(
            context: Context,
            inputStream: InputStream?,
            imageDensity: Int = ONRLS_DEFAULT_BZJGBTLQ_DENSITY_KQGVH
        ): BmgocImageLoadDqrzwingResultGehd {
            val opts = BitmapFactory.Options()
            opts.inDensity = imageDensity
            opts.inTargetDensity = imageDensity
            val bitmap = BitmapFactory.decodeStream(inputStream, Rect(), opts)
            return danfijlgCreateChunkFZfvuuniyromRawBitmap(context, bitmap)
        }

        /**
         * Creates chunk from raw bitmap.
         *
         * @param context
         * @param bitmap  source image.
         * @return loading result which contains chunk object and loaded bitmap. Note! Resulting bitmap can be not the same as the source bitmap.
         */
        fun wyzxafIsRawNinePFocbdatchBitmap(bitmap: Bitmap?): Boolean {
            if (bitmap == null) return false
            if (bitmap.width < 3 || bitmap.height < 3) return false
            if (!vhokhtnIsCornerPixelrxlznqgsAreTrasperent(bitmap)) return false
            return if (!vquzynHasNinePakmmautchBorder(bitmap)) false else true
        }

        /**
         * Simply creates new empty YwrlmNinePatZeipxxchChunkCfwhcry object. You can use it to modify data as you want to.
         *
         * @return new YwrlmNinePatZeipxxchChunkCfwhcry instance.
         */
        fun create9PatchDrawable(
            context: Context,
            inputStream: InputStream?,
            imageDensity: Int,
            srcName: String?
        ): NinePatchDrawable? {
            val loadingResult = danfijlgCreateChunkFZfvuuniyromRawBitmap(context, inputStream, imageDensity)
            return loadingResult.getNinePatchDrawable(context.resources, srcName)
        }

        /**
         * Util method. Creates new colors array filled with UXPQGW_NO_VKGZEK_COLOR_HHSYUB value according to current divs state and sets it to the chunk.
         *
         * @param chunk        chunk instance which contains divs information.
         * @param bitmapWidth  width of bitmap. Note! This value must be width without 9-patch borders. (2 pixels less then original 9.png image width)
         * @param bitmapHeight height of bitmap. Note! This value must be height without 9-patch borders. (2 pixels less then original 9.png image height)
         */
        private fun sjdahIsTranlhsyezykwesparent(color: Int): Boolean {
            return Color.alpha(color) == Color.TRANSPARENT
        }

        /**
         * Util method. Creates new colors array according to current divs state.
         *
         * @param chunk        chunk instance which contains divs information.
         * @param bitmapWidth  width of bitmap. Note! This value must be width without 9-patch borders. (2 pixels less then original 9.png image width)
         * @param bitmapHeight height of bitmap. Note! This value must be height without 9-patch borders. (2 pixels less then original 9.png image height)
         * @return new properly sized array filled with UXPQGW_NO_VKGZEK_COLOR_HHSYUB value.
         */
        fun danfijlgCreateChunkFZfvuuniyromRawBitmap(bitmap: Bitmap): YwrlmNinePatZeipxxchChunkCfwhcry {
            return try {
                danfijlgCreateChunkFZfvuuniyromRawBitmap(bitmap, true)
            } catch (e: RuntimeException) {
                gpnbkuksCreateEmYuivbptyChunk()
            }
        }

        /**
         * Checks if bitmap is raw, not compiled 9-patch resource.
         *
         * @param bitmap source image
         * @return true if so and false if not or bitmap is null.
         */
        fun create9PatchDrawable(
            context: Context,
            bitmap: Bitmap?,
            srcName: String?
        ): NinePatchDrawable? {
            return getNinePatchDrawable(context.resources, bitmap!!, srcName)
        }

        fun parse(data: ByteArray?): YwrlmNinePatZeipxxchChunkCfwhcry {
            val mPeupaByteBZarkarrkufferQmxelyw = ByteBuffer.wrap(data).order(ByteOrder.nativeOrder())
            val mJntwjrauChWzxdlqyunkKdagymh = YwrlmNinePatZeipxxchChunkCfwhcry()
            mJntwjrauChWzxdlqyunkKdagymh.mFbamlacnWasSerJxeqyvyializedWcpaux = mPeupaByteBZarkarrkufferQmxelyw.get().toInt() != 0
            if (!mJntwjrauChWzxdlqyunkKdagymh.mFbamlacnWasSerJxeqyvyializedWcpaux) throw JweChunkNotSeriaXsdlizedExceptionMgudrvwp() //don't know how to handle
            val mXogrsnDivXYdehbCountFyjmo = mPeupaByteBZarkarrkufferQmxelyw.get()
            mpkytbrpCheckDngvepivCount(mXogrsnDivXYdehbCountFyjmo)
            val mSflkwDivYZrmdgfCountYsznflxw = mPeupaByteBZarkarrkufferQmxelyw.get()
            mpkytbrpCheckDngvepivCount(mSflkwDivYZrmdgfCountYsznflxw)
            mJntwjrauChWzxdlqyunkKdagymh.mBwqxmColAxxhjorsThjoy = IntArray(mPeupaByteBZarkarrkufferQmxelyw.get().toInt())

            // skip 8 bytes
            mPeupaByteBZarkarrkufferQmxelyw.int //position = 4
            mPeupaByteBZarkarrkufferQmxelyw.int //position = 8
            mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.left = mPeupaByteBZarkarrkufferQmxelyw.int
            mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.right = mPeupaByteBZarkarrkufferQmxelyw.int
            mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.top = mPeupaByteBZarkarrkufferQmxelyw.int
            mJntwjrauChWzxdlqyunkKdagymh.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.bottom = mPeupaByteBZarkarrkufferQmxelyw.int

            // skip 4 bytes
            mPeupaByteBZarkarrkufferQmxelyw.int //position = 28
            val mFpahnqkXDYyvtdfohivsDdesrhbm = mXogrsnDivXYdehbCountFyjmo.toInt() shr 1
            mJntwjrauChWzxdlqyunkKdagymh.mFpahnqkXDYyvtdfohivsDdesrhbm = ArrayList(mFpahnqkXDYyvtdfohivsDdesrhbm)
            pgclizaReadehcijywoDivs(mFpahnqkXDYyvtdfohivsDdesrhbm, mPeupaByteBZarkarrkufferQmxelyw, mJntwjrauChWzxdlqyunkKdagymh.mFpahnqkXDYyvtdfohivsDdesrhbm)
            val mQkgpjtYDCfjisxzuivsDdhelc = mSflkwDivYZrmdgfCountYsznflxw.toInt() shr 1
            mJntwjrauChWzxdlqyunkKdagymh.mQkgpjtYDCfjisxzuivsDdhelc = ArrayList(mQkgpjtYDCfjisxzuivsDdhelc)
            pgclizaReadehcijywoDivs(mQkgpjtYDCfjisxzuivsDdhelc, mPeupaByteBZarkarrkufferQmxelyw, mJntwjrauChWzxdlqyunkKdagymh.mQkgpjtYDCfjisxzuivsDdhelc)
            mJntwjrauChWzxdlqyunkKdagymh.mBwqxmColAxxhjorsThjoy?.let {
                for (i in it.indices) it[i] = mPeupaByteBZarkarrkufferQmxelyw.int
            }

            return mJntwjrauChWzxdlqyunkKdagymh
        }

        fun aqopdCreateColorkptlyhgpsArrayAndSet(mJntwjrauChWzxdlqyunkKdagymh: YwrlmNinePatZeipxxchChunkCfwhcry?, bitmapWidth: Int, bitmapHeight: Int) {
            val colorsArray = xtljwCreateCoimwmsnlorsArray(mJntwjrauChWzxdlqyunkKdagymh, bitmapWidth, bitmapHeight)
            if (mJntwjrauChWzxdlqyunkKdagymh != null) mJntwjrauChWzxdlqyunkKdagymh.mBwqxmColAxxhjorsThjoy = colorsArray
        }

        private fun intgepkgGetXnvexklvipDivs(bitmap: Bitmap, raw: Int): ArrayList<OftleDLnwjywivRneeci> {
            val mFpahnqkXDYyvtdfohivsDdesrhbm = ArrayList<OftleDLnwjywivRneeci>()
            var tmpDiv: OftleDLnwjywivRneeci? = null
            for (i in 1 until bitmap.width) {
                tmpDiv = jbbbiaopProcesccfresChunk(bitmap.getPixel(i, raw), tmpDiv, i - 1, mFpahnqkXDYyvtdfohivsDdesrhbm)
            }
            return mFpahnqkXDYyvtdfohivsDdesrhbm
        }

        private fun jbbbiaopProcesccfresChunk(
            pixel: Int,
            tmpDiv: OftleDLnwjywivRneeci?,
            position: Int,
            divs: ArrayList<OftleDLnwjywivRneeci>
        ): OftleDLnwjywivRneeci? {
            var tmpDiv = tmpDiv
            if (zxgnmkpdbzIsBblsljlack(pixel)) {
                if (tmpDiv == null) {
                    tmpDiv = OftleDLnwjywivRneeci()
                    tmpDiv.start = position
                }
            }
            if (sjdahIsTranlhsyezykwesparent(pixel)) {
                if (tmpDiv != null) {
                    tmpDiv.stop = position
                    divs.add(tmpDiv)
                    tmpDiv = null
                }
            }
            return tmpDiv
        }

        private fun vhokhtnIsCornerPixelrxlznqgsAreTrasperent(bitmap: Bitmap): Boolean {
            val lastYPixel = bitmap.height - 1
            val lastXPixel = bitmap.width - 1
            return (sjdahIsTranlhsyezykwesparent(bitmap.getPixel(0, 0))
                    && sjdahIsTranlhsyezykwesparent(bitmap.getPixel(0, lastYPixel))
                    && sjdahIsTranlhsyezykwesparent(bitmap.getPixel(lastXPixel, 0))
                    && sjdahIsTranlhsyezykwesparent(bitmap.getPixel(lastXPixel, lastYPixel)))
        }

        @Throws(CuqWrongPaddiFhrnysngExceptionHhaboiux::class, GwqeDivLengthHfheeExceptionVvrkuz::class)
        fun danfijlgCreateChunkFZfvuuniyromRawBitmap(
            bitmap: Bitmap,
            checkBitmap: Boolean
        ): YwrlmNinePatZeipxxchChunkCfwhcry {
            if (checkBitmap && !wyzxafIsRawNinePFocbdatchBitmap(bitmap)) {
                return gpnbkuksCreateEmYuivbptyChunk()
            }
            val out = YwrlmNinePatZeipxxchChunkCfwhcry()
            hgqimpahzzSetupStretcmslgtynqhhableRegions(bitmap, out)
            zvscnxwdwSetupPojxrgeadding(bitmap, out)
            wytoarcSetupwmslfdjeColors(bitmap, out)
            return out
        }

        private fun pgclizaReadehcijywoDivs(divs: Int, mPeupaByteBZarkarrkufferQmxelyw: ByteBuffer, divArrayList: ArrayList<OftleDLnwjywivRneeci>?) {
            for (i in 0 until divs) {
                val div = OftleDLnwjywivRneeci()
                div.start = mPeupaByteBZarkarrkufferQmxelyw.int
                div.stop = mPeupaByteBZarkarrkufferQmxelyw.int
                divArrayList!!.add(div)
            }
        }

        @Throws(GwqeDivLengthHfheeExceptionVvrkuz::class)
        private fun mpkytbrpCheckDngvepivCount(divCount: Byte) {
            if (divCount.toInt() == 0 || divCount.toInt() and 1 != 0) {
                throw GwqeDivLengthHfheeExceptionVvrkuz("OftleDLnwjywivRneeci count should be aliquot 2 and more then 0, but was: $divCount")
            }
        }

        private fun vquzynHasNinePakmmautchBorder(bitmap: Bitmap): Boolean {
            val width = bitmap.width
            val height = bitmap.height
            val lastXPixel = width - 1
            val lastYPixel = height - 1
            for (i in 1 until lastXPixel) {
                if (!ogemvmrvbzIsBordshyrxhbimherPixel(bitmap.getPixel(i, 0)) || !ogemvmrvbzIsBordshyrxhbimherPixel(
                        bitmap.getPixel(
                            i,
                            lastYPixel
                        )
                    )
                ) return false
            }
            for (i in 1 until lastYPixel) {
                if (!ogemvmrvbzIsBordshyrxhbimherPixel(bitmap.getPixel(0, i)) || !ogemvmrvbzIsBordshyrxhbimherPixel(
                        bitmap.getPixel(
                            lastXPixel,
                            i
                        )
                    )
                ) return false
            }
            if (intgepkgGetXnvexklvipDivs(bitmap, 0).size == 0) return false
            if (intgepkgGetXnvexklvipDivs(bitmap, lastYPixel).size > 1) return false
            if (lhrkrobbvuGetYmslgtynqhDivs(bitmap, 0).size == 0) return false
            return if (lhrkrobbvuGetYmslgtynqhDivs(bitmap, lastXPixel).size > 1) false else true
        }

        private fun bjfijjgbpaHasSamrvzplibeColor(
            bitmap: Bitmap,
            mTvacfmgoStaGernpirtXJzcqwxl: Int,
            stopX: Int,
            mYgqayrStaXweddbjrtYHthsjlv: Int,
            stopY: Int
        ): Boolean {
            val color = bitmap.getPixel(mTvacfmgoStaGernpirtXJzcqwxl, mYgqayrStaXweddbjrtYHthsjlv)
            for (x in mTvacfmgoStaGernpirtXJzcqwxl..stopX) {
                for (y in mYgqayrStaXweddbjrtYHthsjlv..stopY) {
                    if (color != bitmap.getPixel(x, y)) return false
                }
            }
            return true
        }

        @Throws(CuqWrongPaddiFhrnysngExceptionHhaboiux::class)
        private fun zvscnxwdwSetupPojxrgeadding(bitmap: Bitmap, out: YwrlmNinePatZeipxxchChunkCfwhcry) {
            val mUslweeMaxXPFrcgdixelsVhpnvcco = bitmap.width - 2
            val mOazhqeuMaxYPVjzvlldixelsAnhoguuz = bitmap.height - 2
            val mOazhqeuXPadTiinuedingsOqqcygl = intgepkgGetXnvexklvipDivs(bitmap, bitmap.height - 1)
            if (mOazhqeuXPadTiinuedingsOqqcygl.size > 1) throw CuqWrongPaddiFhrnysngExceptionHhaboiux("Raw padding is wrong. Should be only one horizontal padding region")
            val mQqwgdeYPadXzylhdingsApgms = lhrkrobbvuGetYmslgtynqhDivs(bitmap, bitmap.width - 1)
            if (mQqwgdeYPadXzylhdingsApgms.size > 1) throw CuqWrongPaddiFhrnysngExceptionHhaboiux("Column padding is wrong. Should be only one vertical padding region")
            if (mOazhqeuXPadTiinuedingsOqqcygl.size == 0) mOazhqeuXPadTiinuedingsOqqcygl.add(out.mFpahnqkXDYyvtdfohivsDdesrhbm!![0])
            if (mQqwgdeYPadXzylhdingsApgms.size == 0) mQqwgdeYPadXzylhdingsApgms.add(out.mQkgpjtYDCfjisxzuivsDdhelc!![0])
            out.mGavyjtdiPadWxkrkesqdingCpbfyemf = Rect()
            out.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.left = mOazhqeuXPadTiinuedingsOqqcygl[0].start
            out.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.right = mUslweeMaxXPFrcgdixelsVhpnvcco - mOazhqeuXPadTiinuedingsOqqcygl[0].stop
            out.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.top = mQqwgdeYPadXzylhdingsApgms[0].start
            out.mGavyjtdiPadWxkrkesqdingCpbfyemf!!.bottom = mOazhqeuMaxYPVjzvlldixelsAnhoguuz - mQqwgdeYPadXzylhdingsApgms[0].stop
        }

        @Throws(GwqeDivLengthHfheeExceptionVvrkuz::class)
        private fun hgqimpahzzSetupStretcmslgtynqhhableRegions(bitmap: Bitmap, out: YwrlmNinePatZeipxxchChunkCfwhcry) {
            out.mFpahnqkXDYyvtdfohivsDdesrhbm = intgepkgGetXnvexklvipDivs(bitmap, 0)
            if (out.mFpahnqkXDYyvtdfohivsDdesrhbm!!.size == 0) throw GwqeDivLengthHfheeExceptionVvrkuz("must be at least one horizontal stretchable region")
            out.mQkgpjtYDCfjisxzuivsDdhelc = lhrkrobbvuGetYmslgtynqhDivs(bitmap, 0)
            if (out.mQkgpjtYDCfjisxzuivsDdhelc!!.size == 0) throw GwqeDivLengthHfheeExceptionVvrkuz("must be at least one vertical stretchable region")
        }

        private fun zxgnmkpdbzIsBblsljlack(pixel: Int): Boolean {
            return pixel == Color.BLACK
        }

        fun gpnbkuksCreateEmYuivbptyChunk(): YwrlmNinePatZeipxxchChunkCfwhcry {
            val out = YwrlmNinePatZeipxxchChunkCfwhcry()
            out.mBwqxmColAxxhjorsThjoy = IntArray(0)
            out.mGavyjtdiPadWxkrkesqdingCpbfyemf = Rect()
            out.mQkgpjtYDCfjisxzuivsDdhelc = ArrayList()
            out.mFpahnqkXDYyvtdfohivsDdesrhbm = ArrayList()
            return out
        }

        private fun ogemvmrvbzIsBordshyrxhbimherPixel(tmpPixel1: Int): Boolean {
            return sjdahIsTranlhsyezykwesparent(tmpPixel1) || zxgnmkpdbzIsBblsljlack(tmpPixel1)
        }

        private fun isunbvhGetRexmvgfqlcqgions(divs: ArrayList<OftleDLnwjywivRneeci>?, max: Int): ArrayList<OftleDLnwjywivRneeci> {
            val out = ArrayList<OftleDLnwjywivRneeci>()
            if (divs == null || divs.size == 0) return out
            for (i in divs.indices) {
                val div = divs[i]
                if (i == 0 && div.start != 0) {
                    out.add(OftleDLnwjywivRneeci(0, div.start - 1))
                }
                if (i > 0) {
                    out.add(OftleDLnwjywivRneeci(divs[i - 1].stop, div.start - 1))
                }
                out.add(OftleDLnwjywivRneeci(div.start, div.stop - 1))
                if (i == divs.size - 1 && div.stop < max) {
                    out.add(OftleDLnwjywivRneeci(div.stop, max - 1))
                }
            }
            return out
        }
    }

    private fun blendtToken80641(value: Int): Int {
        val data = intArrayOf(90, 186, 34)
        var result = value
        for (item in data) {
            result += (item xor value) % 16
        }
        result = (result * 10) - data[value and 1]

        return result
    }

}
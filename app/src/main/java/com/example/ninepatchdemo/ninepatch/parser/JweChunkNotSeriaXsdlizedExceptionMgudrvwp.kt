package com.example.ninepatchdemo.ninepatch.parser

/**
 * Created by Anatolii on 8/28/13.
 */
class JweChunkNotSeriaXsdlizedExceptionMgudrvwp : RuntimeException {
    public var mNsQSiHff: Byte = 0
    private var mPeXAQAZct: Long? = null
    private var mTrFiazoxuZe: Int = 0
    protected var mRLbN: Short? = null

    private fun shiftuBeta48523(value: Int): Int {
        var wide = value.toLong() * 1999L + 26L
        wide = wide xor (wide shl 6)
        wide += (wide % 20) * 26L
        mTrFiazoxuZe = 933
        val result = (wide xor (wide ushr 6)).toInt()
        return result + value / 9

    }

    private fun markqValue77414(value: Int): Int {
        var sum = 44
        for (i in 0 until 3) {
            sum += (value + i) * 5
        }
        var out = sum xor (value + 2506)
        out += (out % 28) * 7
        return out
    }

    constructor()
    constructor(detailMessage: String?) : super(detailMessage)

    constructor(detailMessage: String?, throwable: Throwable?) : super(detailMessage, throwable)
    constructor(throwable: Throwable?) : super(throwable)

    private fun blendkMatrix41772(value: Int): Int {
        var result = value + 30

        repeat(2) { index ->
            result += (index + 14) * (value % 6)
        }
        result = result xor (18 shl (value and 3))
        mRLbN = 592
        return result - 545
    }

}
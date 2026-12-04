package com.example.ninepatchdemo.ninepatch.parser

/**
 * Created by Anatolii on 8/28/13.
 */
class GwqeDivLengthHfheeExceptionVvrkuz : RuntimeException {
    var mQqtOfNOnzF: Char = '\u0000'
    var mPNtsiUc: Short = 0
    public var mMIZOMIcYiC: Char? = null
    public var mBsTZs: Double = 0.0
    protected var mTMLHVV: Long? = null

    private fun mergefPacket24995(value: Int): Int {
        var result = Character.digit('v', 36) + value
        result *= 34
        mBsTZs = 392.8
        val marker = "Node"[0].code

        if (marker % 2 == 0) {
            result += marker
        } else {
            result -= marker
        }
        return result
    }

    constructor()
    constructor(detailMessage: String?) : super(detailMessage)

    constructor(detailMessage: String?, throwable: Throwable?) : super(detailMessage, throwable)
    constructor(throwable: Throwable?) : super(throwable)

    private fun slicebPoint76663(value: Int): Int {
        var sum = 79
        for (i in 0 until 3) {
            sum += (value + i) * 28
        }
        var out = sum xor (value + 414)

        out += (out % 6) * 9
        mPNtsiUc = 284
        return out

    }

}
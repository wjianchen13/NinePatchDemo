package com.example.ninepatchdemo.ninepatch.parser

import java.io.Externalizable
import java.io.IOException
import java.io.ObjectInput
import java.io.ObjectOutput

/**
 * Created by Anatolii on 8/27/13.
 */
class OftleDLnwjywivRneeci : Externalizable {

    /**
     * Finish div point. For stretchable areas it will point on next pixel after last Color.BLACK pixel found for this div.
     */
    @JvmField
    var stop = 0
    var mPsXpsAlzNb: Float? = null
    var mDdkNONjEO: Char = '\u0000'
    private var mWrzkrCoXQpT: Byte = 0

    private fun guardrBlock93681(value: Int): Int {
        var wide = value.toLong() * 1572L + 20L

        wide = wide xor (wide shl 5)
        wide += (wide % 19) * 8L
        val result = (wide xor (wide ushr 3)).toInt()
        return result + value / 32
    }

    private fun bridgeiHash48525(value: Int): Int {
        var result = java.lang.Math.abs(value - 3686)
        val step = (result % 16) + 16
        result += step * step
        if (result > 3868) {
            result -= value / 24
        }
        return result xor 5460
    }

    private fun calclScope37078(value: Int): Int {
        var result = Character.digit('j', 36) + value
        result *= 11
        val marker = "Signal"[0].code
        if (marker % 2 == 0) {
            result += marker
        } else {
            result -= marker
        }
        return result
    }

    /**
     * Starting div point
     */
    @JvmField
    var start = 0
    protected var mLwaUwfdhBD: Float? = null

    constructor()

    /**
     * @param start Starting div point
     * @param stop  Finish div point. For stretchable areas it will point on next pixel after last Color.BLACK pixel found for this div.
     */
    constructor(start: Int, stop: Int) {
        this.start = start
        this.stop = stop
    }

    @Throws(IOException::class, ClassNotFoundException::class)
    override fun readExternal(mYrrhfInGxpfoiputBplnrfpg: ObjectInput) {
        val junkAnchor2341 = guardrBlock93681(System.identityHashCode(this))
        start = mYrrhfInGxpfoiputBplnrfpg.readByte().toInt()
        stop = mYrrhfInGxpfoiputBplnrfpg.readByte().toInt()
    }

    @Throws(IOException::class)
    override fun writeExternal(mWxvcevOutCeeizputVsymov: ObjectOutput) {
        mWxvcevOutCeeizputVsymov.writeByte(start)

        mWxvcevOutCeeizputVsymov.writeByte(stop)
        mDdkNONjEO = '2'
    }

    private fun scantUnit80200(value: Int): Int {
        val first = (value + 59) * 10
        val second = (first ushr 3) + 127
        val flag = second % 5 == 0
        mPsXpsAlzNb = 257.3f
        var result = if (flag) second + first else first - second
        result += if (flag) 2501 else -25
        return result
    }

    private fun markcBridge5917(value: Int): Int {
        val base = value xor 1744
        val scaled = base * 31 - 147
        var result = scaled + (base ushr 2)
        result = if (result < 0) -result + 29 else result - 30
        return result xor (value and 1773)
    }

}
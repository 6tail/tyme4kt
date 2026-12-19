package com.tyme.test

import com.tyme.solar.SolarTime
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * 公历时刻测试
 *
 * @author 6tail
 */
class SolarTimeTest {
    @Test
    fun test0() {
        val time = SolarTime(2023, 1, 1, 13, 5, 20)
        assertEquals("13:05:20", time.getName())
        assertEquals("13:04:59", time.next(-21).getName())
        assertEquals("13:03:59", time.next(-81).getName())
    }

    @Test
    fun test1() {
        val time = SolarTime(2023, 1, 1, 13, 5, 20)
        assertEquals("13:05:20", time.getName())
        assertEquals("14:06:01", time.next(3641).getName())
    }

    @Test
    fun test2() {
        val time = SolarTime(1883, 10, 8, 23, 30, 0)
        assertEquals("寒露", time.getTerm().getName())
        assertEquals("壬戌", time.getLunarHour().getEightChar().month.getName())
    }
}

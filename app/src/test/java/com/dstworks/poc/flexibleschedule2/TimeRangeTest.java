package com.dstworks.poc.flexibleschedule2;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TimeRangeTest {

    @Test
    public void constructorStoresNameAndDuration() {
        TimeRange range = new TimeRange("Work", (byte) 1, (byte) 30, (byte) 15);

        assertEquals("Work", range.getName());
        assertEquals(1, range.getHours());
        assertEquals(30, range.getMinutes());
        assertEquals(15, range.getSeconds());
    }

    @Test
    public void settersUpdateValues() {
        TimeRange range = new TimeRange("a", (byte) 0, (byte) 0, (byte) 0);

        range.setName("b");
        range.setHours((byte) 2);
        range.setMinutes((byte) 3);
        range.setSeconds((byte) 4);

        assertEquals("b", range.getName());
        assertEquals(2, range.getHours());
        assertEquals(3, range.getMinutes());
        assertEquals(4, range.getSeconds());
    }
}

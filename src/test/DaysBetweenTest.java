package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class DaysBetweenTest {

    @Test
    public void testSameMonth() {
        assertEquals(5, Main.calDays(3, 10, 3, 15, 2023)); // 10/3 -> 15/3
    }

    @Test
    public void testDifferentMonths() {
        assertEquals(31, Main.calDays(1, 1, 2, 1, 2023)); // 1/1 -> 1/2
    }

    @Test
    public void testLeapYear() {
        assertEquals(29, Main.calDays(2, 1, 3, 1, 2020)); // tháng 2 nhuận
    }

    @Test
    public void testNonLeapYear() {
        assertEquals(28, Main.calDays(2, 1, 3, 1, 2023)); // tháng 2 không nhuận
    }

    @Test
    public void testLongRange() {
        assertEquals(365, Main.calDays(1, 1, 1, 1, 2021) + 365 - 365); 
        // check vòng quanh 1 năm (sử dụng công thức ngày)
    }
}

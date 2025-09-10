package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class FibonacciArrayTest {

    @Test
    public void testNegativeInput() {
        assertEquals(-1, Main.fibonacciArray(-5));
    }

    @Test
    public void testZero() {
        assertEquals(0, Main.fibonacciArray(0));
    }

    @Test
    public void testOne() {
        assertEquals(1, Main.fibonacciArray(1));
    }

    @Test
    public void testSmallNumber() {
        assertEquals(5, Main.fibonacciArray(5)); // 0,1,1,2,3,5
    }

    @Test
    public void testLargerNumber() {
        assertEquals(55, Main.fibonacciArray(10));
    }
}

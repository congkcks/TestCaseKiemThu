package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class SumTest {

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        assertEquals(-1, Main.Sum(arr, 0));
    }

    @Test
    public void testSingleElement() {
        int[] arr = {5};
        assertEquals(5, Main.Sum(arr, arr.length));
    }

    @Test
    public void testMultipleElements() {
        int[] arr = {1, 2, 3, 4};
        assertEquals(10, Main.Sum(arr, arr.length));
    }

    @Test
    public void testNegativeNumbers() {
        int[] arr = {-1, -2, -3};
        assertEquals(-6, Main.Sum(arr, arr.length));
    }
}

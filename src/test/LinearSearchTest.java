package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class LinearSearchTest {

    @Test
    public void testFoundAtBeginning() {
        int[] arr = {5, 2, 3};
        assertEquals(0, Main.linearSearch(arr, 5, arr.length));
    }

    @Test
    public void testFoundAtEnd() {
        int[] arr = {1, 2, 7};
        assertEquals(2, Main.linearSearch(arr, 7, arr.length));
    }

    @Test
    public void testNotFound() {
        int[] arr = {1, 2, 3};
        assertEquals(-1, Main.linearSearch(arr, 9, arr.length));
    }

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        assertEquals(-1, Main.linearSearch(arr, 1, arr.length));
    }
}

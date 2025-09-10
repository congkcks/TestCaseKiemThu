package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class SelectionSortTest {

    @Test
    public void testSortedArray() {
        int[] arr = {1, 2, 3};
        Main.selectionSort(arr);
        assertArrayEquals(new int[]{1, 2, 3}, arr);
    }

    @Test
    public void testReverseArray() {
        int[] arr = {3, 2, 1};
        Main.selectionSort(arr);
        assertArrayEquals(new int[]{1, 2, 3}, arr);
    }

    @Test
    public void testRandomArray() {
        int[] arr = {4, 1, 3, 2};
        Main.selectionSort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4}, arr);
    }

    @Test
    public void testDuplicateValues() {
        int[] arr = {2, 3, 2, 1};
        Main.selectionSort(arr);
        assertArrayEquals(new int[]{1, 2, 2, 3}, arr);
    }

    @Test
    public void testSingleElement() {
        int[] arr = {5};
        Main.selectionSort(arr);
        assertArrayEquals(new int[]{5}, arr);
    }
}

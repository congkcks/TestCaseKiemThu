package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class MergeArrayTest {

    @Test
    public void testMergeNormal() {
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        int[] c = new int[a.length + b.length];
        Main.cal(a, a.length, b, b.length, c);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, c);
    }

    @Test
    public void testEmptyA() {
        int[] a = {};
        int[] b = {2, 4, 6};
        int[] c = new int[b.length];
        Main.cal(a, a.length, b, b.length, c);
        assertArrayEquals(new int[]{2, 4, 6}, c);
    }

    @Test
    public void testEmptyB() {
        int[] a = {1, 3, 5};
        int[] b = {};
        int[] c = new int[a.length];
        Main.cal(a, a.length, b, b.length, c);
        assertArrayEquals(new int[]{1, 3, 5}, c);
    }

    @Test
    public void testBothEmpty() {
        int[] a = {};
        int[] b = {};
        int[] c = new int[0];
        Main.cal(a, a.length, b, b.length, c);
        assertArrayEquals(new int[]{}, c);
    }

    @Test
    public void testOverlapValues() {
        int[] a = {1, 2, 3};
        int[] b = {2, 3, 4};
        int[] c = new int[a.length + b.length];
        Main.cal(a, a.length, b, b.length, c);
        assertArrayEquals(new int[]{1, 2, 2, 3, 3, 4}, c);
    }
}

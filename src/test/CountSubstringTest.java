package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class CountSubstringTest {

    @Test
    public void testNullOrEmpty() {
        assertEquals(-1, Main.countSubstring(null, "a"));
        assertEquals(-1, Main.countSubstring("abc", null));
        assertEquals(-1, Main.countSubstring("abc", ""));
    }

    @Test
    public void testNoMatch() {
        assertEquals(0, Main.countSubstring("abc", "z"));
    }

    @Test
    public void testOneOccurrence() {
        assertEquals(1, Main.countSubstring("hello", "ell"));
    }

    @Test
    public void testMultipleOccurrences() {
        assertEquals(2, Main.countSubstring("ababab", "ab"));
    }

    @Test
    public void testOverlapOccurrences() {
        assertEquals(2, Main.countSubstring("aaaa", "aa")); // "aa" ở [0-1] và [1-2]
    }

    @Test
    public void testFullMatch() {
        assertEquals(1, Main.countSubstring("abc", "abc"));
    }
}

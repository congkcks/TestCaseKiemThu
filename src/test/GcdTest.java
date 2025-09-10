package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class GcdTest {

    @Test
    public void testOneZero() {
        assertEquals(5, Main.gcd(5, 0)); // b = 0
        assertEquals(7, Main.gcd(0, 7)); // a = 0
    }

    @Test
    public void testEqualNumbers() {
        assertEquals(6, Main.gcd(6, 6));
    }

    @Test
    public void testAGreaterThanB() {
        assertEquals(2, Main.gcd(10, 2));
    }

    @Test
    public void testBLargerThanA() {
        assertEquals(4, Main.gcd(8, 12));
    }

    @Test
    public void testPrimeNumbers() {
        assertEquals(1, Main.gcd(7, 13));
    }
}

package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class IsPrimeTest {

    @Test
    public void testLessThanTwo() {
        assertFalse(Main.isPrime(-1));
        assertFalse(Main.isPrime(0));
        assertFalse(Main.isPrime(1));
    }

    @Test
    public void testPrimeNumbers() {
        assertTrue(Main.isPrime(2));
        assertTrue(Main.isPrime(3));
        assertTrue(Main.isPrime(17));
    }

    @Test
    public void testCompositeNumbers() {
        assertFalse(Main.isPrime(4));
        assertFalse(Main.isPrime(9));
        assertFalse(Main.isPrime(15));
    }
}

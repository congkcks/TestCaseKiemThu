package test;

import static org.junit.Assert.*;
import org.junit.Test;
import main.Main;

public class GiaiPhuongTrinhBac2Test {
    @Test
    public void testVoSoNghiem() {
        assertEquals("Vô số nghiệm", Main.solve(0, 0, 0));
    }

    @Test
    public void testVoNghiem() {
        assertEquals("Vô nghiệm", Main.solve(0, 0, 5));
    }

    @Test
    public void testMotNghiem() {
        assertEquals("Một nghiệm: x = -2.0", Main.solve(0, 2, 4));
    }

    @Test
    public void testVoNghiemDeltaAm() {
        assertEquals("Vô nghiệm", Main.solve(1, 1, 5));
    }

    @Test
    public void testNghiemKep() {
        assertEquals("Một nghiệm kép: x = -1.0", Main.solve(1, 2, 1));
    }

    @Test
    public void testHaiNghiem() {
        String result = Main.solve(1, -3, 2);
        assertTrue(result.contains("Hai nghiệm phân biệt"));
    }
}

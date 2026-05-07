package projava;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestTest {

    @Test
    void 近代オリンピック開始以前() {
        assertFalse(new projava.Test().isSummerOlympicYear(1888), "1888年");
        assertFalse(new projava.Test().isSummerOlympicYear(1892), "1892年");
        assertFalse(new projava.Test().isSummerOlympicYear(1895), "1895年");
        assertTrue(new projava.Test().isSummerOlympicYear(1896), "1896年");

    }

    @Test
    void 四年周期の一般的な開催年() {
        int[] years = {1900, 1920, 1964, 1936, 2000};
        for (int year : years) {
            assertTrue(new projava.Test().isSummerOlympicYear(year), year + "年");
        }
    }

    @Test
    void 四年周期から外れる非開催年() {
        int[] years = {1905, 1907, 1925, 1967, 2001};
        for (int year : years) {
            assertFalse(new projava.Test().isSummerOlympicYear(year), year + "年");
        }
    }

    @Test
    void 戦争またはパンデミックで中止となった年() {
        int[] years = {1916, 1940, 1944, 2020};
        for (int year : years) {
            assertFalse(new projava.Test().isSummerOlympicYear(year), year + "年");
        }
    }

    @Test
    void 四年間隔ではない例外的な開催年() {
        assertTrue(new projava.Test().isSummerOlympicYear(2021), "2021年");
    }

    @Test
    void 境界値上限() {
        assertDoesNotThrow(() -> new projava.Test().isSummerOlympicYear(2031));
        assertDoesNotThrow(() -> new projava.Test().isSummerOlympicYear(2032));
        assertThrows(IllegalArgumentException.class, () -> new projava.Test().isSummerOlympicYear(2033));
        assertThrows(IllegalArgumentException.class, () -> new projava.Test().isSummerOlympicYear(2054));
    }
}
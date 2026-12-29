package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class ChuoiTienIchTest {

    private final ChuoiTienIch ct = new ChuoiTienIch();

    @Test
    public void testDaoNguoc() {
        assertEquals("cba", ct.daoNguoc("abc"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    public void testLaDoiXung(String s) {
        assertTrue(ct.laDoiXung(s));
    }

    @ParameterizedTest
    @CsvSource({
        "java, 2",
        "fpoly, 2",
        "xyz, 1",
        "bcd, 0"
    })
    public void testDemNguyenAm(String s, int mongDoi) {
        assertEquals(mongDoi, ct.demNguyenAm(s));
    }
}
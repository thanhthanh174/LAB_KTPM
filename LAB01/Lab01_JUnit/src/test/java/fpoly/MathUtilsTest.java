package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest {

    private final MathUtils math = new MathUtils();

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 5, 13, 97})
    public void testNguyenTo(int n) {
        assertTrue(math.isPrime(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-5, 0, 1, 4, 100})
    public void testKhongNguyenTo(int n) {
        assertFalse(math.isPrime(n));
    }

    @ParameterizedTest
    @CsvSource({
        "1, 2, 3, 3",
        "9, 2, 3, 9",
        "1, 8, 3, 8",
        "-1, -2, -3, -1",
        "5, 5, 5, 5"
    })
    public void testMax(int a, int b, int c, int mongDoi) {
        assertEquals(mongDoi, math.max(a, b, c));
    }
}
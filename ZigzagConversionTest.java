import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ZigzagConversionTest {

    private final ZigzagConversion solution = new ZigzagConversion();

    @Test
    void testExample1() {
        assertEquals("PAHNAPLSIIGYIR", solution.convert("PAYPALISHIRING", 3));
    }

    @Test
    void testExample2() {
        assertEquals("PINALSIGYAHRPI", solution.convert("PAYPALISHIRING", 4));
    }

    @Test
    void testNumRowsOne() {
        assertEquals("PAYPALISHIRING", solution.convert("PAYPALISHIRING", 1));
    }

    @Test
    void testNumRowsGreaterThanLength() {
        assertEquals("AB", solution.convert("AB", 5));
    }

    @Test
    void testEmptyString() {
        assertEquals("", solution.convert("", 3));
    }

    @Test
    void testSingleCharacter() {
        assertEquals("A", solution.convert("A", 1));
        assertEquals("A", solution.convert("A", 2));
    }

    @Test
    void testTwoCharacters() {
        assertEquals("AB", solution.convert("AB", 1));
        assertEquals("AB", solution.convert("AB", 2));
    }

    @Test
    void testThreeRowsShortString() {
        assertEquals("ABC", solution.convert("ABC", 3));
    }
}
package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: аль нэг нь 0")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
        assertEquals(0, calc.multiply(0, 5));
    }

    @Test
    @DisplayName("multiply: нэг нь сөрөг")
    void multiplyOneNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: хоёул сөрөг")
    void multiplyBothNegative() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: хязгаарын утга, халилтгүй")
    void multiplyMaxByOne() {
        assertEquals(Integer.MAX_VALUE, calc.multiply(Integer.MAX_VALUE, 1));
    }

    @Test
    @DisplayName("multiply: int-ийн хязгаараас халвал ArithmeticException")
    void multiplyOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: тэнцүү хуваагдана")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: үлдэгдэлтэй бол таслагдана")
    void divideTruncates() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: сөрөг тоо 0-ийг чиглэн таслагдана")
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("divide: хуваагдагч 0")
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад IllegalArgumentException")
    void divideByZeroThrows() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
        assertEquals("0-д хуваах боломжгүй", ex.getMessage());
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfHalf() {
        assertEquals(25.0, calc.percentOf(50, 200), 0.0001);
    }

    @Test
    @DisplayName("percentOf: 100-аас их хувь")
    void percentOfOverHundred() {
        assertEquals(150.0, calc.percentOf(3, 2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: хуваагч 0 үед 0 буцаана")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.0001);
    }
}

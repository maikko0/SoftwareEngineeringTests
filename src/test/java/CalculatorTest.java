import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions .*;

    class CalculatorTest {

        Calculator calculator = new Calculator();

        @Test
        void testSubtract() {
            assertEquals(6, calculator.subtract(10, 4));
            assertEquals(-5, calculator.subtract(5, 10));
        }

        @Test
        void testDivide() {
            assertEquals(5.0, calculator.divide(20, 4));

            assertThrows(IllegalArgumentException.class, () -> {
                calculator.divide(10, 0);
            });
        }

        @ParameterizedTest
        @CsvSource({
                "2, 3, 5",
                "-1, 1, 0",
                "-5, -5, -10",
                "0, 0, 0"
        })
        void testAddParametrized(int a, int b, int expected) {
            assertEquals(expected, calculator.add(a, b));
        }
    }
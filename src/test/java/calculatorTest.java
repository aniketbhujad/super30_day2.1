import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class calculatorTest {

    @Test
    public void testCalculator() {

        calculator c = new calculator();

        assertEquals(30, c.add(10, 20));

        assertEquals(10, c.subtract(20, 10));

        assertEquals(200, c.multiply(10, 20));

        assertEquals(5, c.divide(20, 4));

        assertThrows(ArithmeticException.class, () -> c.divide(10, 0));

        System.out.println("All test cases passed!");
    }
}
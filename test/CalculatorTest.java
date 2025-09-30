import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    public void testAddingOfTwoIntegerNumbers() {
        Calculator calculatorTestObject = new Calculator();
        int result = calculatorTestObject.addTwoIntegerNumbers(5, 10);
        assertEquals(15, result);
    }
}

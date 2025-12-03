package OpertorTests;

import calculator.Calculator;
import operations.Multiplication;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class MultiplicationTest {

    @Test
    public void Multiplication() {
        Multiplication a = new Multiplication();
        assertEquals(20.0, a.operate(10, 2), 0.0001);
    }

    @Test
    public void testSimpleMultiplication() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("2*3");
        assertEquals(6.0, result, 0.0001);
    }
}

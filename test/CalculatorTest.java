import calculator.Calculator;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    // ==== טסטים עם מספרים שלמים ====
    @Test
    public void testSimpleAddition() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("1+2");
        assertEquals(3.0, result, 0.0001);
    }

    @Test
    public void testMultiplication() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("4*3");
        assertEquals(12.0, result, 0.0001);
    }

    @Test
    public void testDivision() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("12/3");
        assertEquals(4.0, result, 0.0001);
    }

    @Test
    public void testDivisionByZero() {
        Calculator calc = new Calculator();
        assertThrows(ArithmeticException.class, () -> calc.evaluate("8/0"));
    }

    @Test
    public void testMultipleDigits() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("12+34");
        assertEquals(46.0, result, 0.0001);
    }

    @Test
    public void testOperatorPrecedence() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("1+2*6");
        assertEquals(13.0, result, 0.0001);
    }

    @Test
    public void testWhitespaceIgnored() {
        Calculator calc = new Calculator();
        double result = calc.evaluate(" 1 + 3 ");
        assertEquals(4.0, result, 0.0001);
    }

    @Test
    public void testInvalidInputThrowsException() {
        Calculator calc = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calc.evaluate(""));
    }

    @Test
    public void testParentheses() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("(1+2)*6");
        assertEquals(18.0, result, 0.0001);
    }

    @Test
    public void testNestedParentheses() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("((1+2)*6)+3");
        assertEquals(21.0, result, 0.0001);
    }

    @Test
    public void testDecimalAddition() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("1.2+2.3");
        assertEquals(3.5, result, 0.0001);
    }

    @Test
    public void testDecimalSubtraction() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("3.4-2.3");
        assertEquals(1.1, result, 0.0001);
    }

    @Test
    public void testDecimalMultiplication() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("2.5*3");
        assertEquals(7.5, result, 0.0001);
    }

    @Test
    public void testDecimalDivision() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("5/2");
        assertEquals(2.5, result, 0.0001);
    }

    @Test
    public void testDecimalWithParentheses() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("(1.5+1.5)*3");
        assertEquals(9.0, result, 0.0001);
    }

    @Test
    public void testDecimalNestedParentheses() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("((1.5+1.5)*3)+6.75");
        assertEquals(15.75, result, 0.0001);
    }

    @Test
    public void testDecimalOperatorPrecedence() {
        Calculator calc = new Calculator();
        double result = calc.evaluate("1.5+2*3");
        assertEquals(7.5, result, 0.0001);
    }

    @Test
    public void testDecimalWhitespaceIgnored() {
        Calculator calc = new Calculator();
        double result = calc.evaluate(" 1.5 + 3 ");
        assertEquals(4.5, result, 0.0001);
    }

    @Test
    public void testDecimalDivisionByZero() {
        Calculator calc = new Calculator();
        assertThrows(ArithmeticException.class, () -> calc.evaluate("8.0/0"));
    }
    @Test
    public void testNegativeNumbers() {
        Calculator calc = new Calculator();
        assertEquals(-5.0, calc.evaluate("-5"), 0.0001);
        assertEquals(-5.0, calc.evaluate("-(2+3)"), 0.0001);
        assertEquals(1.0, calc.evaluate("3 + -2"), 0.0001);
        assertEquals(-7.0, calc.evaluate("-1*7"), 0.0001);
        assertEquals(5.0, calc.evaluate("-10 + 15"), 0.0001);
    }

}

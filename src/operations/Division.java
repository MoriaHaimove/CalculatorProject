package operations;
public class Division extends Operator {

    @Override
    public int operate(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
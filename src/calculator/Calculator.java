package calculator;

public class Calculator {

    public double evaluate(String expr) {
        if (expr == null) throw new IllegalArgumentException("Expression is null");
        expr = expr.replaceAll("\\s+", "");
        if (expr.isEmpty()) throw new IllegalArgumentException("Expression is empty");

        return parseExpression(expr);
    }

    private double parseExpression(String expr) {
        TokenStream ts = new TokenStream(expr);
        double value = parseAddSub(ts);

        if (ts.hasNext()) {
            throw new IllegalArgumentException("Unexpected character: " + ts.peek());
        }

        return value;
    }

    private double parseAddSub(TokenStream ts) {
        double value = parseMulDiv(ts);

        while (ts.hasNext()) {
            char op = ts.peek();
            if (op == '+' || op == '-') {
                ts.next();
                double right = parseMulDiv(ts);
                value = (op == '+') ? value + right : value - right;
            } else {
                break;
            }
        }
        return value;
    }

    private double parseMulDiv(TokenStream ts) {
        double value = parseFactor(ts);

        while (ts.hasNext()) {
            char op = ts.peek();
            if (op == '*' || op == '/') {
                ts.next();
                double right = parseFactor(ts);
                if (op == '*') value *= right;
                else {
                    if (right == 0) throw new ArithmeticException("Division by zero");
                    value /= right;
                }
            } else break;
        }
        return value;
    }

    private double parseFactor(TokenStream ts) {
        if (!ts.hasNext()) throw new IllegalArgumentException("Unexpected end");

        char c = ts.peek();
        if (Character.isDigit(c) || c == '.') {
            return ts.readNumber();
        }
        if (c == '-') {
            ts.next();
            return -parseFactor(ts);
        }
        if (c == '+') {
            ts.next();
            return parseFactor(ts);
        }
        if (c == '(') {
            ts.next();
            double value = parseAddSub(ts);
            if (!ts.hasNext() || ts.next() != ')') {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            return value;
        }

        throw new IllegalArgumentException("Invalid character: " + c);
    }
    private static class TokenStream {
        private final String s;
        private int index = 0;

        TokenStream(String s) { this.s = s; }

        boolean hasNext() { return index < s.length(); }

        char peek() { return s.charAt(index); }

        char next() { return s.charAt(index++); }

        double readNumber() {
            int start = index;
            while (hasNext() && (Character.isDigit(peek()) || peek() == '.')) {
                index++;
            }
            return Double.parseDouble(s.substring(start, index));
        }
    }
}

package sq.jenkins;

public class Calculator {

    private int unusedVariable = 42; // Kept from Exp 9

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }

    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }
    public boolean isPositive1(int number) {
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else if (number > 0) {
            return true;
        } else {
            return false;
        }
    }

    // Required entry point for `java -jar app.jar` inside Docker
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Calculator App Running inside Docker!");
        System.out.println("10 + 5 = " + calc.add(10, 5));
        System.out.println("10 - 5 = " + calc.subtract(10, 5));
        System.out.println("10 * 5 = " + calc.multiply(10, 5));
        System.out.println("10 / 5 = " + calc.divide(10, 5));
    }
}
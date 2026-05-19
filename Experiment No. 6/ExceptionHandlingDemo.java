/*
3. Create a package `ExceptionHandlingDemo` containing classes `Calculator` and `DivisionException`.

   * The `Calculator` class should have a method `divide(int a, int b)` that performs division.
   * If `b` is zero, throw a custom exception `DivisionException` with an appropriate error message.
   * Handle the exception in the main program and display an error message instead of crashing.

*/
class DivisionException extends Exception {

    DivisionException(String message) {
        super(message);
    }
}

class Calculator {

    static int divide(int a, int b) throws
            DivisionException {
        if (b == 0) {
            throw new DivisionException("Cannot divide by zero");
        }
        return a / b;
    }
}

public class ExceptionHandlingDemo {

    public static void main(String[] args) {
        try {
            int result = Calculator.divide(10, 0);
            System.out.println("Result: " + result);
        } catch (DivisionException e) {
            System.out.println("Exception : " + e.getMessage());
        }
    }
}

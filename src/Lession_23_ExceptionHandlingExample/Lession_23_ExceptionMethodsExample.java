package Lession_23_ExceptionHandlingExample;

//Exception Methods in Java
//When an exception occurs, Java provides useful methods to help us understand what went wrong.
//
//We'll learn three methods:
//1. getMessage() – Returns only the exception message
//2. toString() – Returns the exception class name along with its message
//3. printStackTrace() – displays detailed information about where the exception occurred.
//   printStackTrace() displays detailed debugging information, including:
//      - Exception type.
//      - Exception message.
//      - Java file name.
//      - Line number where the exception occurred.
//      - Method call sequence that led to the exception.

public class Lession_23_ExceptionMethodsExample {

    public static void main(String[] args) {

        try {
            int result = 100 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {

            // Method 1: getMessage()
            System.out.println("Message: " + e.getMessage());

            // Method 2: toString()
            System.out.println("Exception Details: " + e.toString());

            // Method 3: printStackTrace()
            e.printStackTrace();
        }

        System.out.println("Program completed.");
    }
}
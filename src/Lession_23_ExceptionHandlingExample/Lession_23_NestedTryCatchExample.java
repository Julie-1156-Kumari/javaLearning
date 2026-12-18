package Lession_23_ExceptionHandlingExample;

// Nested try catch
/*
* A try-catch block inside another try block is called nested try-catch.
*
* */

public class Lession_23_NestedTryCatchExample {
    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e) {
                System.out.println("Division error!");
            }

            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        }
    }
}
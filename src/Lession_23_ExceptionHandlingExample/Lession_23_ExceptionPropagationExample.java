
package Lession_23_ExceptionHandlingExample;

//exception propagation
//
// Exception propagation means an exception moves from one method to its calling method
// until a suitable catch block handles it.

public class Lession_23_ExceptionPropagationExample {

    public static void main(String[] args) {

        try {

            methodOne();

        } catch (ArithmeticException e) {

            System.out.println("Exception handled in main: "
                    + e.getMessage());

        }

        System.out.println("Program completed.");
    }

    static void methodOne() {

        System.out.println("Inside methodOne");

        methodTwo();
    }

    static void methodTwo() {

        System.out.println("Inside methodTwo");

        methodThree();
    }

    static void methodThree() {

        System.out.println("Inside methodThree");

        int result = 10 / 0;

        System.out.println(result);
    }
}

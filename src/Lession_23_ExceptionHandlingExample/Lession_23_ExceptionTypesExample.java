
package Lession_23_ExceptionHandlingExample;

import java.io.FileReader;
import java.io.IOException;

public class Lession_23_ExceptionTypesExample {

    public static void main(String[] args) {

        // Unchecked exception example
        try {

            int result = 100 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {

            System.out.println("Unchecked Exception: " + e.getMessage());

        }

        // Checked exception example
        try {

            FileReader reader = new FileReader("employee.txt");
            reader.close();

        } catch (IOException e) {

            System.out.println("Checked Exception: " + e.getMessage());

        }

        System.out.println("Program completed.");
    }
}


/*
* What are checked exceptions?
    A checked exception is checked by the Java compiler.

    If a method might throw a checked exception, you must either:
    - Handle it using try-catch, or
    - Declare it using throws.
    Examples:
    - IOException
    - FileNotFoundException
    - SQLException
    - InterruptedException

* What are unchecked exceptions?
    An unchecked exception is not checked by the compiler.

    You are not required to handle it using try-catch or declare it using throws.

    Examples:
    - ArithmeticException
    - NullPointerException
    - ArrayIndexOutOfBoundsException
    - NumberFormatException
*
*/

/*
* Understand the difference
    Checked exception	                        Unchecked exception
    Checked by compiler	                        Not checked by compiler
    Must handle or declare	                    Handling or declaring isn't compulsory
    Usually recoverable external problems	    Often programming errors or invalid operations
    Example: IOException	                    Example: ArithmeticException
*
*
* */

/*
* Understand the exception hierarchy
*                                      Throwable
*       Error                                               Exception
    (Serious JVM/system problems)                      (Conditions applications may handle)

                                                            RuntimeException
                                                          (Unchecked exceptions)
*
* Checked exceptions are generally subclasses of Exception other than RuntimeException and its subclasses
*
*
* Remember:
    - Error represents serious problems that applications generally should not try to handle.
    - Exception represents exceptional conditions that applications may handle.
    - RuntimeException and its subclasses are unchecked.
*
* */
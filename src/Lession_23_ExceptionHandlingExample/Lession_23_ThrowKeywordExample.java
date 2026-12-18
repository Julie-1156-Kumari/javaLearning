
package Lession_23_ExceptionHandlingExample;

// throw Keyword
// throw actually throws an exception

public class Lession_23_ThrowKeywordExample {

    public static void main(String[] args) {

        int availableStock = 0;

        try {

            if (availableStock <= 0) {
                throw new ArithmeticException("Product is out of stock!");
            }

            System.out.println("Product purchased successfully.");

        } catch (ArithmeticException e) {

            System.out.println("Purchase failed: " + e.getMessage());

        }

        System.out.println("Shopping process completed.");
    }
}


/*
* It means:
    1. new ArithmeticException(...) creates an exception object.
    2. throw throws that exception.
    3. Java immediately stops executing the remaining statements in the current try block.
    4. Java searches for a matching catch block.
    5. The catch block handles the exception.
*
*/
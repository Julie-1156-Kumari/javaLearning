package Lession_23_ExceptionHandlingExample;

//Using multi-catch
//We can combine them using the | operator.

/*
* Understanding Multi-catch:
*   - ArithmeticException: handles arithmetic errors.
    - |: separates the exception types.
    - ArrayIndexOutOfBoundsException: handles invalid array indexes.
    - e: gives access to the caught exception.
* */

public class Lession_23_MultiCatchExample {

    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            int result = numbers[5] / 0;

            System.out.println(result);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) { //Multi-catch

            System.out.println("Something went wrong!");
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}


/*
* Without multi-catch
* We can write separate catch blocks:
*
* try {
        int[] numbers = {10, 20, 30};

        int result = numbers[5] / 0;

        } catch (ArithmeticException e) {
            System.out.println("Something went wrong: " + e.getMessage());

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Something went wrong: " + e.getMessage());
    }
*
* */
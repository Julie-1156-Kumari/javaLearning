package Lession_23_ExceptionHandlingExample;

// Finally Block
// The finally block normally executes even if an exception occurs or a return statement is used.
// There are exceptional circumstances, such as JVM termination, where it may not execute.

public class Lession_23_FinallyBlockExample {

    public static void main(String[] args) {

        int totalBooks = 10;
        int borrowedPeople = 0;

        try {

            int booksPerPerson = totalBooks / borrowedPeople;

            System.out.println("Books per person: " + booksPerPerson);

        } catch (ArithmeticException e) {

            System.out.println("Error: Number of people cannot be zero.");

        } finally {

            System.out.println("Library transaction process finished.");

        }

        System.out.println("Program continues...");
    }
}

/*
* Here's what happens:
    1. Java enters the try block.
    2. Division by zero causes an ArithmeticException.
    3. Java skips the remaining statements in try.
    4. Java executes the matching catch block.
    5. Java executes the finally block.
    6. Java continues with the statement after the entire try-catch-finally structure.

*
*/
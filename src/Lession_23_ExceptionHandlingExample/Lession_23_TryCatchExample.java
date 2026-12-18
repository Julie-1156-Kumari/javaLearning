package Lession_23_ExceptionHandlingExample;
//Exception Handling
/*
* Java provides Exception Handling to help us handle
* these situations without abruptly terminating the program.
*/

//try and catch

public class Lession_23_TryCatchExample {

    public static void main(String[] args) {

        int totalBill = 1500;
        int numberOfCustomers = 0;

        //The code that might cause an exception goes inside the try block
        try {
            int amountPerCustomer = totalBill / numberOfCustomers;

            System.out.println("Each customer pays: " + amountPerCustomer);

        } catch (ArithmeticException e) {  //If an exception occurs inside try, Java looks for a matching catch block to handle it.

            System.out.println("Error: Cannot divide the bill by zero customers.");

        }

        System.out.println("Restaurant billing process completed.");
    }
}

/*
* ArithmeticException
* This is a Java exception that occurs during an invalid arithmetic operation, such as integer division by zero.
*/

/*
* 'e'
* This is a variable that holds information about the exception. We can use e.getMessage() to see its message.
*/
package Lession_23_ExceptionHandlingExample;

// Try With Resources

/*
* Imagine your application creates a file and writes customer information into it.

    After finishing the work, the file should be closed.

    Previously, we could use finally to close resources manually.
    But Java provides a simpler approach called try-with-resources.

    It automatically closes resources when the try block finishes, even if an exception occurs.
*
* */


import java.io.FileWriter;
import java.io.IOException;

public class Lession_23_TryWithResourcesExample {

    public static void main(String[] args) {

        try (FileWriter writer = new FileWriter("customer.txt")) { //try-with-resources

            writer.write("Customer Name: Rahul\n");
            writer.write("Customer ID: 101\n");
            writer.write("Account Status: Active\n");

            System.out.println("Customer information saved successfully.");

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());

        }

        System.out.println("Program completed.");
    }
}


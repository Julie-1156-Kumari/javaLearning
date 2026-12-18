package Lession_24_FileHandlingExample;

import java.io.FileWriter;
import java.io.IOException;

public class Lession_24_AppendFileExample {

    public static void main(String[] args) {

        // Appends new content to the end of the file.
        // The second argument true enables append mode.
        // Remember: false or omitting the second argument overwrites; true appends.

        try (FileWriter writer = new FileWriter("patient.txt", true)) {

            writer.write("Transaction: Rs. 5000\n");

            System.out.println("Transaction added successfully!");

        } catch (IOException e) {
            System.out.println("Unable to save transaction.");
        }
    }
}
package Lession_24_FileHandlingExample;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Lession_24_BufferedWriterExample {

    public static void main(String[] args) {

        //BufferedWriter helps write text using a buffer instead of directly writing every small piece to the underlying writer
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("employees.txt"))) {

            writer.write("Employee: Rahul");
            writer.newLine();

            writer.write("Employee: Amit");
            writer.newLine();

            writer.write("Employee: Priya");

            System.out.println("Employee records saved!");

        } catch (IOException e) {
            System.out.println("Unable to write employee records.");
        }
    }
}
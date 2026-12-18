package Lession_24_FileHandlingExample;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/*
* Imagine you're developing an online document management system. Customers upload PDF files, images, and other documents.

    Unlike text files, these files contain binary data. Java provides byte streams to handle them.
    - FileInputStream – reads bytes from a file.
    - FileOutputStream – writes bytes into a file.
*
*
* */

public class Lession_24_ByteStreamExample {

    public static void main(String[] args) {

        try (
                FileInputStream input =
                        new FileInputStream("Math.docx");

                FileOutputStream output =
                        new FileOutputStream("copy.pdf")
        ) {

            int data;

            while ((data = input.read()) != -1) {
                output.write(data);
            }

            System.out.println("File copied successfully!");

        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }
}
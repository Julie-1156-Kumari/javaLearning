package Lession_24_FileHandlingExample;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Lession_24_BufferedReaderExample {

    public static void main(String[] args) {

        //BufferedReader – reads text efficiently, usually line by line.
        //BufferedReader is a wrapper around another reader. It does not independently open a file
        try (BufferedReader reader =
                     new BufferedReader(new FileReader("customer.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Unable to read employee records.");
        }
    }
}
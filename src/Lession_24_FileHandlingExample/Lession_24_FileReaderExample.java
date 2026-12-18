package Lession_24_FileHandlingExample;

import java.io.FileReader;
import java.io.IOException;

/*
*
* Understand the important lines
    - FileReader – opens a text file for reading.
    - reader.read() – reads one character at a time.
    - '-1' – indicates the end of the file.
    - (char) character – converts the integer value into a character.
    - try-with-resources – automatically closes the reader.
* */

public class Lession_24_FileReaderExample {

    public static void main(String[] args) {

        try (FileReader reader = new FileReader("student.txt")) {

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.out.println("Unable to read the file.");
        }
    }
}
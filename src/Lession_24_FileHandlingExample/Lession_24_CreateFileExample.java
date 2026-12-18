package Lession_24_FileHandlingExample;

import java.io.File;
import java.io.IOException;


/*
* Real-world problem
    Imagine you're developing a university management system. Whenever a new student registers,
    the system needs to create a separate file for their admission record.

    Java provides the File class for working with file and directory paths.
*
* */

public class Lession_24_CreateFileExample {

    public static void main(String[] args) {

        File studentFile = new File("student.txt");

        try {
            if (studentFile.createNewFile()) {
                System.out.println("Student file created successfully!");
            } else {
                System.out.println("File already exists.");
            }

        } catch (IOException e) {
            System.out.println("Unable to create file.");
        }
    }
}

//Remember: new File() represents a file path; createNewFile() creates the actual file
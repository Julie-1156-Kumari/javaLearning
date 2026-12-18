package Lession_24_FileHandlingExample;

import java.io.File;

/*
* Real-world problem
    Imagine you're developing a university management system.
    You want to organize student documents separately:
*
*   University/
        Students/
        Teachers/
        Fees/
*
*   Instead of storing every document in one location, we create directories (folders).
    Java provides mkdir() and mkdirs() for this.
*
* */

public class Lession_24_CreateDirectoryExample {

    public static void main(String[] args) {

        File directory = new File("University/Students");

        if (directory.mkdirs()) {
            System.out.println("Directories created successfully!");
        } else {
            System.out.println("Directory already exists or creation failed.");
        }
    }
}
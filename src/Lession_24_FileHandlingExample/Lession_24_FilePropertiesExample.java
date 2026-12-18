package Lession_24_FileHandlingExample;

import java.io.File;

/*
* Real-world problem
    Imagine you're developing an employee management system. Before opening an employee's document, the application needs to check:
    - Does the file exist?
    - Is it actually a file or a directory?
    - Can the application read it?
    - Can the application modify it?
    - What is its name and size?
    Java's File class provides methods for these checks.
*
* */

public class Lession_24_FilePropertiesExample {

    public static void main(String[] args) {

        File employeeFile = new File("employee.txt");

        System.out.println("Exists: " + employeeFile.exists());
        System.out.println("Is File: " + employeeFile.isFile());
        System.out.println("Is Directory: " + employeeFile.isDirectory());
        System.out.println("Can Read: " + employeeFile.canRead());
        System.out.println("Can Write: " + employeeFile.canWrite());
        System.out.println("File Name: " + employeeFile.getName());
        System.out.println("File Size: " + employeeFile.length() + " bytes");
        System.out.println("Absolute Path: " + employeeFile.getAbsolutePath());
    }
}
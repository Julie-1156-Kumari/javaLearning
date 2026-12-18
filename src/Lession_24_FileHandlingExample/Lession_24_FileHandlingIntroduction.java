package Lession_24_FileHandlingExample;

import java.io.FileWriter;
import java.io.IOException;

public class Lession_24_FileHandlingIntroduction {

    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("patient.txt");

            writer.write("Patient Name: Rahul\n");
            writer.write("Patient ID: 101\n");
            writer.write("Department: Cardiology\n");

            writer.close();

            System.out.println("Patient details saved successfully!");

        } catch (IOException e) {
            System.out.println("Unable to save patient details.");
        }
    }
}

/*
* Java provides several classes and APIs for file operations.
    Class/API	                    Purpose
    File	                        Represents files and directories
    FileWriter	                    Writes text into files
    FileReader	                    Reads text from files
    BufferedWriter	                Efficiently writes text
    BufferedReader	                Efficiently reads text
    FileInputStream	                Reads binary data
    FileOutputStream	            Writes binary data
    Path and Files	                Modern file-system operations
*
*  */
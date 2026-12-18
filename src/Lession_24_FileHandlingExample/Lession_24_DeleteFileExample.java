package Lession_24_FileHandlingExample;

import java.io.File;

public class Lession_24_DeleteFileExample {

    public static void main(String[] args) {

        File file = new File("temporary.txt");

        if (file.delete()) {
            System.out.println("File deleted successfully!");
        } else {
            System.out.println("File not found or deletion failed.");
        }
    }
}
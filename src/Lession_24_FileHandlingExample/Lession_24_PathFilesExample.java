package Lession_24_FileHandlingExample;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.StandardCopyOption;

public class Lession_24_PathFilesExample {

    public static void main(String[] args) {

        //Modern approach
        Path filePath = Path.of("customer.txt");

        try {
            Files.writeString(filePath, "Customer: Rahul");

            String content = Files.readString(filePath);

            System.out.println(content);

        } catch (IOException e) {
            System.out.println("File operation failed.");
        }


        Path directory = Path.of("CustomerRecords");
        Path file = directory.resolve("customer.txt");
        Path copiedFile = directory.resolve("customer_backup.txt");
        Path movedFile = directory.resolve("customer_moved.txt");

        try {
            // 1. Create directory
            Files.createDirectories(directory);

            // 2. Create file
            if (Files.notExists(file)) {
                Files.createFile(file);
            }

            // 3. Write content
            Files.writeString(file, "Customer: Rahul");

            // 4. Read content
            String content = Files.readString(file);
            System.out.println("Content: " + content);

            // 5. Check existence
            System.out.println("Exists: " + Files.exists(file));

            // 6. Copy file
            Files.copy(file, copiedFile,
                    StandardCopyOption.REPLACE_EXISTING);

            // 7. Move / Rename file
            Files.move(file, movedFile,
                    StandardCopyOption.REPLACE_EXISTING);

            // 8. Display file size
            System.out.println("Size: " +
                    Files.size(movedFile) + " bytes");

            // 9. Delete copied file
            Files.delete(copiedFile);

            System.out.println("All operations completed!");

        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }
}
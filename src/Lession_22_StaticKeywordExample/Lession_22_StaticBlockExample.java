package Lession_22_StaticKeywordExample;

/* Static Blocks
* A static block is a block of code declared using the static keyword.
    It executes automatically when the class is initialized,
    before the class's main() method begins executing when that class is the entry point.
* Syntax:
* static {
        // Initialization code
    }
*
*
* */


class ApplicationConfig {

    static String applicationName;

    static {
        System.out.println("Loading application configuration...");

        applicationName = "Inventory Management System";

        System.out.println("Configuration loaded.");
    }

    static void displayApplicationName() {
        System.out.println("Application: " + applicationName);
    }
}

public class Lession_22_StaticBlockExample {

    public static void main(String[] args) {

        System.out.println("Main method started.");

        ApplicationConfig.displayApplicationName();

        System.out.println("Main method completed.");
    }
}


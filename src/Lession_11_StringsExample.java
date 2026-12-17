import java.util.Scanner;

public class Lession_11_StringsExample {
    public static void loginValidaiton(){
        Scanner scanner = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "java123";

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (username.equals(correctUsername)
                && password.equals(correctPassword)) {

            System.out.println("Login successful!");

        } else {

            System.out.println("Invalid username or password!");
        }

        scanner.close();
    }
    public static void main(String[] args) {
        String firstName = "Rahul";
        String lastName = "Sharma";

        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);

        String fullName = firstName + " " + lastName;

        System.out.println("Full Name: " + fullName);

        //Important String methods
        String message = "Hello Java Programming";

        // Find String length
        System.out.println(message.length());

        // Convert to uppercase
        System.out.println(message.toUpperCase());

        // Convert to lowercase
        System.out.println(message.toLowerCase());

        // Get a character by index
        System.out.println(message.charAt(0));

        // Check whether text exists
        System.out.println(message.contains("Java"));

        // Replace text
        System.out.println(message.replace("Java", "Python"));

        // Extract part of a String
        System.out.println(message.substring(6, 10));

        //Important concept — == vs equals()
        String name1 = "Rahul";
        String name2 = "Rahul";

        System.out.println(name1 == name2);
        System.out.println(name1.equals(name2));
        /* Note:
        * Both may print true in this example,
        * but they check different things:-
        * '==' checks whether two references point to the same object.
        * equals() checks whether the String contents are equal.
        * */

        System.out.println("--------------Real world example------------------\n");
        System.out.println("Login Validation \n");
        loginValidaiton();
    }
}

import java.util.Scanner;

public class Lession_08_LoopsExample {
    public static void atmPINvalidation(){
        Scanner scanner = new Scanner(System.in);

        int correctPin = 1234;
        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter your PIN: ");
            int enteredPin = scanner.nextInt();

            if (enteredPin == correctPin) {
                System.out.println("Login successful!");
                break;
            } else {
                attempts++;
                System.out.println("Incorrect PIN!");
            }
        }

        if (attempts == 3) {
            System.out.println("Your account is temporarily locked.");
        }
    }

    public static void main(String[] args) {
        //for loop
        System.out.println("For Loop : ");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }

        System.out.println("-------------------------------");
        System.out.println("While Loop : ");
        //while loop
        int i = 0;
        while (i <= 5) {
            System.out.println("Number: " + i);
            i++;
        }

        System.out.println("-------------------------------");
        System.out.println("Do While : ");
        //do..while
        i = 0;
        do {
            System.out.println("Number: " + i);
            i++;
        } while (i <= 5);

        System.out.println("-------------Real World Program------------------- ");
        System.out.println("TM PIN Validation ");
        //ATM PIN Validation
        atmPINvalidation();
    }
}

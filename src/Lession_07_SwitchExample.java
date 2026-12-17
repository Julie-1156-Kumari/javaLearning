import java.util.Scanner;

public class Lession_07_SwitchExample {
    /**
     * We are passing the existing Scanner object from main() to another method.
     * This is called passing an object as a method argument.
     * public static void operatorResult(int a, int b, Scanner input)
     * */
    public static void operatorResult(int a, int b, Scanner input) {
        System.out.println("Select Operator sign: ");
        System.out.println("+ Addition");
        System.out.println("- Subtraction");
        System.out.println("/ Division");
        System.out.println("* Multiplication");
        System.out.println("0 Exit");

        System.out.println("Enter your operator: ");
        char operator = input.next().charAt(0);

        switch (operator) {

            case '+':
                System.out.println("Result: " + (a + b));
                break;

            case '-':
                System.out.println("Result: " + (a - b));
                break;

            case '/':
                if(b == 0) {
                    System.out.println("Result: Not possible");
                }else {
                    System.out.println("Result: " + (double) (a / b));
                }
                break;

            case '*':
                System.out.println("Result: " + (a * b));
                break;

            default:
                System.out.println("Invalid option!");
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Banking Menu");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");

        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Your balance is ₹10,000");
                break;

            case 2:
                System.out.println("Deposit option selected");
                break;

            case 3:
                System.out.println("Withdraw option selected");
                break;

            case 4:
                System.out.println("Thank you for using our bank!");
                break;

            default:
                System.out.println("Invalid option!");
        }

        System.out.println("Enter a number for 'a': ");
        int a = scanner.nextInt();
        System.out.println("Enter a number for 'b': ");
        int b = scanner.nextInt();
        operatorResult(a, b, scanner);

        scanner.close();

    }
}

import java.util.Scanner;

public class Lession_06_ConditionalStatements {
    public static void checkElseIf(int marks){

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }

        System.out.print("Enter your marks: ");
        int marks = scanner.nextInt();
        checkElseIf(marks);

        scanner.close();
    }
}

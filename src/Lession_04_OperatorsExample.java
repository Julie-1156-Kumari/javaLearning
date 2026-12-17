public class Lession_04_OperatorsExample {
    public static void main(String[] args) {
        int a = 20;
        int b = 10;

        // Arithmetic operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // Comparison operators
        System.out.println("Is a greater than b? " + (a > b));
        System.out.println("Are a and b equal? " + (a == b));

        // Logical operators
        boolean isAdult = true;
        boolean hasId = true;

        System.out.println("Can enter? " + (isAdult && hasId));
    }
}

public class Lession_12_MethodsExample {
    // Method without parameters and return value
    public static void greetUser(String name) {

        System.out.println("Welcome, " + name);
    }

    public static int addNumbers(int a, int b) {
        int result = a + b;
        return result;
    }

    //Method overloading -> having multiple methods but same name
    //Important: Changing only the return type does not create a valid overloaded method.
    //           The parameter list must be different.
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double deposit(double balance, double amount) {

        balance = balance + amount;

        return balance;
    }

    //Banking Application -> Real-world example
    public static double withdraw(double balance, double amount) {

        if (amount > balance) {
            System.out.println("Insufficient balance");
            return balance;
        }

        balance = balance - amount;

        return balance;
    }

    public static void main(String[] args) {

        greetUser("Rahul");
        greetUser("Priya");
        greetUser("Amit");

        int total = addNumbers(20, 30);
        System.out.println("Total: " + total + "\n");

        // Method overloading
        //  means creating multiple methods with the same name but different parameter lists.
        System.out.println("-------------------------------");
        System.out.println("Method overloading: \n");
        System.out.println(add(10, 20));
        System.out.println(add(10, 20, 30));
        System.out.println(add(10.5, 20.5) + "\n");

        //Banking Application
        System.out.println("---------------Real-world example----------------");
        System.out.println("Banking Application: \n");

        double balance = 10000;
        balance = deposit(balance, 5000);
        System.out.println("After deposit: " + balance);

        balance = withdraw(balance, 2000);
        System.out.println("After withdrawal: " + balance);
    }
}

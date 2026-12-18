package Lession_21_AccessModifiersExample;

/* PRIVATE ACCESS MODIFIER
* Private means a variable or method can only be accessed directly inside the class where it is declared.
    For example, imagine a bank account. Your account balance should not be directly changed by anyone.
    Instead, you should use controlled methods such as deposit() and getBalance().
*
*/

class BankAccount {

    private double balance = 5000; // Private variable

    public void displayBalance() {
        System.out.println("Account Balance: " + balance);
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
}

public class Lession_21_PrivateExample {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.displayBalance();

        account.deposit(2000);

        account.displayBalance();

        // System.out.println(account.balance);
        // This would cause a compilation error.
    }
}


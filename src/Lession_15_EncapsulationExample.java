class BankAccount {
    //Use private to protect data
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Lession_15_EncapsulationExample {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.deposit(5000);
        account.deposit(2000);

        System.out.println("Balance: " + account.getBalance());

        System.out.println("-----------------------------------------");
        System.out.println("Getter and Setter ");
        System.out.println("-----------------------------------------");
        GetterSetterEmployee employee = new GetterSetterEmployee();
        employee.setName("Sumesh");
        System.out.println("Employee Name: " + employee.getName());
    }
}

/*
* What are getters and setters?
- Getter: A method that returns a private variable's value.
- Setter: A method that changes a private variable's value, usually after validation.
*/
class GetterSetterEmployee {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }
}


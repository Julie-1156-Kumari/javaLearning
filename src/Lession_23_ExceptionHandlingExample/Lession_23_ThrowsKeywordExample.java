
package Lession_23_ExceptionHandlingExample;

public class Lession_23_ThrowsKeywordExample {

    public static void main(String[] args) {

        try {

            withdrawMoney(5000, 7000);

        } catch (Exception e) {

            System.out.println("Transaction failed: " + e.getMessage());

        }

        System.out.println("Banking process completed.");
    }

    static void withdrawMoney(int balance, int amount) throws Exception {

        if (amount > balance) {
            throw new Exception("Insufficient account balance!");
        }

        System.out.println("Withdrawal successful.");
        System.out.println("Remaining balance: " + (balance - amount));
    }
}
/*
*   throw vs throws
        throw	                                    throws
    Actually throws an exception	        Declares possible exceptions
    Used inside a method or block	        Used in a method declaration
    Followed by an exception object	        Followed by exception class names
* */

package Lession_23_ExceptionHandlingExample;

public class Lession_23_CustomExceptionExample {

    public static void main(String[] args) {

        int orderAmount = 300;

        try {

            validateOrder(orderAmount);

            System.out.println("Order placed successfully!");

        } catch (MinimumOrderAmountException e) {

            System.out.println("Order failed: " + e.getMessage());

        }
    }

    static void validateOrder(int amount)
            throws MinimumOrderAmountException {

        if (amount < 500) {
            throw new MinimumOrderAmountException(
                    "Minimum order amount must be Rs. 500."
            );
        }
    }
}

// Custom checked exception
class MinimumOrderAmountException extends Exception {

    MinimumOrderAmountException(String message) {
        super(message);
    }
}

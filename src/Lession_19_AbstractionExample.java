/*
* Abstraction means hiding unnecessary implementation details
*  and showing only the essential features to the user.

* Think about an ATM machine:
* When you withdraw money:
    - You enter your PIN.
    - You enter the withdrawal amount.
    - You receive your money.
* You don't need to know how the ATM communicates with the bank server
* or verifies the transaction internally.
* That's abstraction!


* Java supports abstraction mainly through:
    1. Abstract classes
    2. Interfaces
* Today, let's understand abstract classes first.

*
* An abstract class is a class that cannot be used to create objects directly.
* We declare it using the "abstract" keyword.
* abstract class Payment {
    abstract void processPayment();
   }
*/


abstract class Payment1 {

    abstract void processPayment();

    public void paymentSuccess() {
        System.out.println("Payment successful!");
    }
}

class UPIPayment1 extends Payment1 {

    @Override
    void processPayment() {
        System.out.println("Processing UPI payment...");
    }
}

class CreditCardPayment1 extends Payment1 {

    @Override
    void processPayment() {
        System.out.println("Processing credit card payment...");
    }
}

public class Lession_19_AbstractionExample {

    public static void main(String[] args) {

        Payment1 payment;

        payment = new UPIPayment1();
        payment.processPayment();
        payment.paymentSuccess();

        System.out.println("----------------");

        payment = new CreditCardPayment1();
        payment.processPayment();
        payment.paymentSuccess();
    }
}

/*
 * Remember the four OOP concepts we've learned:
    1. Encapsulation — Protect data.
    2. Inheritance — Reuse code.
    3. Polymorphism — One reference, different behaviors.
    4. Abstraction — Hide implementation details.
    5. Interface — A contract that different classes can implement.
 *
*/
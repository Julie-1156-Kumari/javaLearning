/*
*Polymorphism means "many forms."

In Java, polymorphism allows the same method call to behave differently depending on which object is using it.

For example, imagine a payment application:
- Credit card payment processes a card transaction.
- UPI payment processes a UPI transaction.
- Cash payment processes a cash transaction.
*
* payment = new CreditCardPayment();
* payment.processPayment();
* Although the reference type is Payment, the actual object is CreditCardPayment.
* Therefore, Java executes the overridden method inside CreditCardPayment.
*
* Java executes the appropriate implementation according to the actual object.
* This is runtime polymorphism.
*/


class Payment {

    public void processPayment() {
        System.out.println("Processing general payment");
    }
}

class CreditCardPayment extends Payment {

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment");
    }
}

class UPIPayment extends Payment {

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment");
    }
}

public class Lession_18_PolymorphismExample {

    public static void main(String[] args) {

        Payment payment;

        payment = new CreditCardPayment();
        payment.processPayment();

        payment = new UPIPayment();
        payment.processPayment();

        payment = new Payment();
        payment.processPayment();
    }
}

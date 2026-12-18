package Lession_22_StaticKeywordExample;

/* Final Keyword
*   The final keyword is used when we want to prevent something from being changed, overridden, or inherited, depending on where it is applied.

    There are three important uses:
    1. Final variables.
    2. Final methods.
    3. Final classes.
*
*/




public class Lession_22_FinalVariableExample {

    public static void main(String[] args) {

        //Final variables
        //A final variable can be assigned only once.
        final double PI = 3.14159;

        System.out.println("PI: " + PI);

        // PI = 3.14; // Compilation error
        //Why?
        //Because after assigning a value to PI,
        //Java does not allow you to assign another value to it.

        //----------------------------------
        //Static final variables
        //Now combine static and final.
        //- static means the variable belongs to the class.
        //- final means its value cannot be reassigned.
        //Together, static final creates a class-level constant.

        //access these variables using the class name:
        //We don't need to create an object
        System.out.println(ApplicationSettings.APPLICATION_NAME);

        System.out.println(ApplicationSettings.MAX_LOGIN_ATTEMPTS);

        System.out.println(ApplicationSettings.GST_RATE);

    }
}

//Static final variables
class ApplicationSettings {
    //Why use uppercase names?
    //Java convention recommends writing constants in uppercase, with underscores separating words.
    static final String APPLICATION_NAME = "Inventory Management System";

    static final int MAX_LOGIN_ATTEMPTS = 3;

    static final double GST_RATE = 18.0;

}

/*
* Final methods
    A final method cannot be overridden by a child class
*
* class Payment {
        final void paymentStatus() {
            System.out.println("Payment completed.");
        }
    }

    class OnlinePayment extends Payment {
        // Cannot override paymentStatus()
    }
*/

/* Final classes
* A final class cannot be extended by another class.
*
* final class SecurityConfiguration {
        void display() {
            System.out.println("Security configuration");
        }
    }
    // Compilation error:
    // class CustomSecurity extends SecurityConfiguration

*
*
*/
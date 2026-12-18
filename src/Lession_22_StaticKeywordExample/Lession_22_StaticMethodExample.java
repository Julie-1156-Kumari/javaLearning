package Lession_22_StaticKeywordExample;

/* Static Methods
* A static method is a method that belongs to the class itself.
    We can call it using the class name without creating an object.
    - Math.max(10, 20);
    * Here:
        - Math is a Java class.
        - max() is a static method.
        - We don't need to create a Math object.
*
*/


class ElectricityBill {

    static double calculateBill(int units) {

        double bill;

        if (units <= 100) {
            bill = units * 3.0;
        } else if (units <= 300) {
            bill = (100 * 3.0) + ((units - 100) * 5.0);
        } else {
            bill = (100 * 3.0)
                    + (200 * 5.0)
                    + ((units - 300) * 7.0);
        }

        return bill;
    }
}

public class Lession_22_StaticMethodExample {

    public static void main(String[] args) {
        //We called the method directly using the class name.
        double customer1Bill = ElectricityBill.calculateBill(80);
        double customer2Bill = ElectricityBill.calculateBill(200);
        double customer3Bill = ElectricityBill.calculateBill(400);

        System.out.println("Customer 1 Bill: ₹" + customer1Bill);
        System.out.println("Customer 2 Bill: ₹" + customer2Bill);
        System.out.println("Customer 3 Bill: ₹" + customer3Bill);
    }
}


/* Important rule: Static methods cannot directly access instance variables
*
*  class Employee {

        String employeeName = "Rahul";

        static void displayName() {
            System.out.println(employeeName); // Compilation error
        }
    }

    Why?
        Because employeeName belongs to an object, but displayName() belongs to the class.
        Java doesn't know which employee object's name it should display.
*
* Correct approach:
* class Employee {
        String employeeName;

        Employee(String employeeName) {
            this.employeeName = employeeName;
        }

        static void displayName(Employee employee) { // Pass the object as a parameter
            System.out.println(employee.employeeName);
        }
    }
*
* Remember this rule
    Variable	                    Method	                            Can access directly?
     Static	                        Static	                                    Yes
     Instance	                    Instance	                                Yes
     Static	                        Instance	                                Yes
     Instance	                    Static	                                    No
*/


/* "this" -> Keyword
 * One important additional concept: this
    Inside an instance method, Java provides a keyword called this
    The this keyword is used in instance context, not in a static context.
*
* this refers to the current object
    class Employee {

        String employeeName;

        Employee(String employeeName) {
            this.employeeName = employeeName;
        }

        void displayName() {
            System.out.println(this.employeeName);
        }
    }
*
* Can we use this inside a static method? -> NO
* class Employee {
        String employeeName = "Rahul";
        static void displayName() {
            System.out.println(this.employeeName); //Compilation error
        }
    }
    * Why?
        A static method belongs to the class, not an individual object.
        Java doesn't know which object's this reference it should use.
*
*/

/*
* Remember this distinction
    Feature	                 Instance method	                 Static method
    this keyword	            Allowed	                          Not allowed
    Instance variables	        Direct access	            Requires object reference
    Static variables	        Direct access	                  Direct access
    Instance methods	        Direct access	            Requires object reference
    Static methods	            Direct access	                  Direct access

*
*/
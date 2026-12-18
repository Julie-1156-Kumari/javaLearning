package Lession_21_AccessModifiersExample;

/*
* PUBLIC ACCESS MODIFIER
*
*/

class Employee {

    public String name = "Rahul";  //Public variable-> The variable name is public, so other accessible classes can access it.

    public void displayName() {  // Public method -> Other classes can call this method
        System.out.println("Employee Name: " + name);
    }
}

public class Lession_21_PublicExample {

    public static void main(String[] args) {

        Employee employee = new Employee(); // Create an object -> created an object of the Employee class

        System.out.println(employee.name); // Access the public variable -> access the variable using the object

        employee.displayName();
    }
}

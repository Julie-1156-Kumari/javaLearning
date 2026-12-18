package Lession_21_AccessModifiersExample;

/* Protected Access Modifier
* The protected access modifier allows access:
    1. Within the same class.
    2. Within the same package.
    3. From subclasses (child classes),
        even if they are in another package, subject to Java's protected-access rules.
*/



class Employee1 {

    protected String name = "Rahul"; //Protected variables

    protected double salary = 50000; //Protected variables

    protected void displayDetails() {  // Protected Method -> Manager inherits the protected variables and method from Employee

        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

class Manager extends Employee1 {

    public void displayManagerDetails() {
        //The child class can access the inherited protected variable directly -> Inheritance
        System.out.println("--------------From Manager Class-------------");
        System.out.println("Manager Name: " + name);
        System.out.println("Manager Salary: " + salary);

        System.out.println("---------------From Employee1 Class-------------");
        //The child class can also call the protected method inherited from its parent -> Inheritance
        displayDetails();
    }
}

public class Lession_21_ProtectedExample {

    public static void main(String[] args) {

        Manager manager = new Manager();

        manager.displayManagerDetails();
    }
}


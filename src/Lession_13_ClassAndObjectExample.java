public class Lession_13_ClassAndObjectExample {
    public static void main(String[] args) {
        // Creating an object -> Actual house
        Employee employee1 = new Employee();

        // Assigning values
        employee1.name = "Rahul";
        employee1.age = 25;
        employee1.salary = 45000;

        // Calling method
        employee1.displayDetails();

        System.out.println("-----------------------------");
        Employee employee2 = new Employee();
        employee2.name = "Manisha";
        employee2.age = 33;
        employee2.salary = 55000;
        employee2.displayDetails();
    }
}

/*
 *A class is a blueprint or template used to create objects.
    Think about a house:
    - House blueprint = Class.
    - Actual houses built from that blueprint = Objects.
 */

class Employee {  //class-> Blueprint
    // Variables (Properties)
    String name;
    int age;
    double salary;

    // Method (Behaviour)
    void displayDetails() {

        System.out.println("Employee Name: " + name);
        System.out.println("Employee Age: " + age);
        System.out.println("Employee Salary: " + salary);
    }
}

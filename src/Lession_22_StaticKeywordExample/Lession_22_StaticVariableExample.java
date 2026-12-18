package Lession_22_StaticKeywordExample;

/* Static Variable
* Imagine a company has 100 employees. Every employee has:
    - A different name.
    - A different employee ID.
    - The same company name.
* Should we store the company name separately in every employee object? Not necessarily.
  We can use a static variable shared by all employees.
*
*/


class Employee {

    String employeeName;
    int employeeId;

    static String companyName = "Tech Solutions";

    Employee(String employeeName, int employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Company Name: " + companyName);
        System.out.println("----------------------");
    }
}

public class Lession_22_StaticVariableExample {

    public static void main(String[] args) {

        Employee employee1 = new Employee("Rahul", 101);
        Employee employee2 = new Employee("Priya", 102);
        Employee employee3 = new Employee("Amit", 103);

        employee1.displayDetails();
        employee2.displayDetails();
        employee3.displayDetails();

        //Access a static variable using the class name
        System.out.println("Direct Access from Class");
        System.out.println(Employee.companyName);
    }
}


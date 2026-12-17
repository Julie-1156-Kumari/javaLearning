public class Lession_02_VariableExample {
    public static void main(String[] args) {
        String employeeName = "Rahul";
        int employeeAge = 25;
        double employeeSalary = 45000.50;

        // Display employee information
        System.out.println("Employee Details");
        System.out.println("-----------------------");

        System.out.println("Name: " + employeeName);
        System.out.println("Age: " + employeeAge);
        System.out.println("Salary: " + employeeSalary);

        System.out.println("-----------------------");

        double increment = 5000;
        employeeSalary = employeeSalary + increment;
        System.out.println("Updated Salary: " + employeeSalary);
    }
}

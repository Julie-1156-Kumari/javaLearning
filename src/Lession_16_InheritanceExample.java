class MainEmployee {
    String name;
    double salary;

    public void displayEmployeeDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends MainEmployee {

    public void manageTeam() {
        System.out.println(name + " is managing the team.");
    }
}

public class Lession_16_InheritanceExample {

    public static void main(String[] args) {

        Manager manager = new Manager();

        manager.name = "Rahul";
        manager.salary = 50000;

        manager.displayEmployeeDetails();
        manager.manageTeam();
    }
}
public class Lession_14_ConstructorExample {
    public static void main(String[] args) {
        ConstructorEmployee employee1 = new ConstructorEmployee("Rahul", 25, 45000);

        ConstructorEmployee employee2 = new ConstructorEmployee("Priya", 28, 60000);

        employee1.displayDetails();

        System.out.println("----------------");

        employee2.displayDetails();
        System.out.println("\n");
        System.out.println("---------------Real world example----------------");
        System.out.println("Product Details ");
        System.out.println("-------------------------------------------------\n");
        Product product1 = new Product("Laptop", 55000);
        Product product2 = new Product("Mobile", 25000);

        product1.displayProduct();

        System.out.println("------------------------------------------------");

        product2.displayProduct();
    }
}

class ConstructorEmployee {

    String name;
    int age;
    double salary;

    // Constructor
    ConstructorEmployee(String employeeName, int employeeAge, double employeeSalary) {

        name = employeeName;
        age = employeeAge;
        salary = employeeSalary;
    }

    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }
}

//Real World Example
class Product {

    String productName;
    double price;

    Product(String productName, double price) {

        this.productName = productName;
        this.price = price;
    }

    void displayProduct() {

        System.out.println("Product: " + productName);
        System.out.println("Price: ₹" + price);
    }
}
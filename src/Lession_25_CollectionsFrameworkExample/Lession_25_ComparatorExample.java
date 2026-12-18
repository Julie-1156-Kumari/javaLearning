
package Lession_25_CollectionsFrameworkExample;

/*
*
* Comparator is another interface used to define custom sorting rules without changing the class's natural ordering.

    For example, our company may want:
        - One sorting rule by salary.
        - Another sorting rule by employee name.
*
* compare()
*
* */

import java.util.ArrayList;
import java.util.Comparator;

class StaffMember {

    int id;
    String name;
    double salary;

    StaffMember(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}

public class Lession_25_ComparatorExample {
    public static void main(String[] args) {

        ArrayList<StaffMember> employees = new ArrayList<>();

        employees.add(new StaffMember(101, "Rahul", 50000));
        employees.add(new StaffMember(102, "Priya", 70000));
        employees.add(new StaffMember(103, "Amit", 40000));

        // Sort by employee name
        employees.sort(
                Comparator.comparing(employee -> employee.name)
        );

        System.out.println("Employees Sorted by Name:");

        for (StaffMember employee : employees) {
            System.out.println(employee);
        }

        //sort by salary -> descending salary:

        employees.sort(
                Comparator.comparingDouble(
                        (StaffMember employee) -> employee.salary
                ).reversed()
        );

        System.out.println("Employees Sorted by Salary: ");

        for (StaffMember employee : employees) {
            System.out.println(employee);
        }



        //For shoppingOrder
        ArrayList<ShoppingOrder> orders = new ArrayList<>();

        orders.add(new ShoppingOrder(101, "Rahul", 5000));
        orders.add(new ShoppingOrder(102, "Priya", 2000));
        orders.add(new ShoppingOrder(103, "Amit", 4000));

        // Sort by order amount
        orders.sort(Comparator.comparingDouble(order -> order.amount));

        System.out.println("Orders Sorted by Amount in ascending order:");

        for (ShoppingOrder order : orders) {
            System.out.println(order);
        }


        //Sort by customer name:
        orders.sort(Comparator.comparing(order -> order.customerName));

        System.out.println("Orders Sorted by CustomerName:");
        for (ShoppingOrder order : orders) {
            System.out.println(order);
        }

        //Sort by amount in descending order:

        orders.sort(
                Comparator.comparingDouble(
                        (ShoppingOrder order) -> order.amount
                ).reversed()
        );
        System.out.println("Orders Sorted by Amount in descending order:");
        for (ShoppingOrder order : orders) {
            System.out.println(order);
        }



        //Sort by amount, then by customer name:

        /*
        *
        * This is called multi-level sorting.

            For example, if two orders have the same amount,
        *   Java compares their customer names to determine their order
        *
        *  */

        orders.sort(
                Comparator.comparingDouble((ShoppingOrder order) -> order.amount)
                        .thenComparing(order -> order.customerName)
        );
        System.out.println("Orders Sorted by OrderAmount then Sorted by CustomerName:");
        for (ShoppingOrder order : orders) {
            System.out.println(order);
        }


    }
}


class ShoppingOrder {

    int orderId;
    String customerName;
    double amount;

    ShoppingOrder(int orderId, String customerName, double amount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return orderId + " - " + customerName + " - " + amount;
    }
}

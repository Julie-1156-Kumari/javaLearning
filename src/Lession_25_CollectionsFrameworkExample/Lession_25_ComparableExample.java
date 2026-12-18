package Lession_25_CollectionsFrameworkExample;

//Comparable is an interface used to define the default or natural sorting order of objects.
//For example, we can decide that employees should normally be sorted by salary
// compareTo()

import java.util.ArrayList;
import java.util.Collections;

public class Lession_25_ComparableExample {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", 50000));
        employees.add(new Employee(102, "Priya", 70000));
        employees.add(new Employee(103, "Amit", 40000));

        //Sorting using natural ordering
        Collections.sort(employees);

        System.out.println("Employees Sorted by Salary: ");

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}


class Employee implements Comparable<Employee>{

    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    //Here:
    //- this.salary represents the current employee's salary.
    //- other.salary represents the salary of the employee being compared.

    @Override
    public int compareTo(Employee other){
        return  Double.compare(this.salary, other.salary);
    }

    @Override
    public String toString() {
        return name + " " + id + " " + salary;
    }
}
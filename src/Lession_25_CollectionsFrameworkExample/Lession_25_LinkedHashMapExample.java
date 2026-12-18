package Lession_25_CollectionsFrameworkExample;

//LinkedHashMap stores data in key-value pairs, just like HashMap.
//The main difference is that LinkedHashMap maintains insertion order by default.


/*
*
* Characteristics:
    - Keys must be unique.
    - Values can be duplicated.
    - Maintains insertion order.
    - Allows one null key and multiple null values.
    - Updating an existing key does not change its original insertion position.
*
* */


//employee attendance system

/*
*
* Imagine a company records employees in the order they check in.
* We want to store each employee's ID and name while preserving the order in which they were registered.
*
* */

import java.util.LinkedHashMap;

public class Lession_25_LinkedHashMapExample {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> attendance = new LinkedHashMap<>();

        //Record employee attendance
        attendance.put(103, "Rahul");
        attendance.put(104, "Romio");
        attendance.put(101, "Priya");
        attendance.put(102, "Amit");

        System.out.println("Attendance: " +  attendance);

        //Retrieve employee
        System.out.println("Employee 103: " +  attendance.get(103));

        //update employee name
        System.out.println("Update 102: " + attendance.put(102, "Romi"));

        //Add another employee
        attendance.put(100, "Aaini");

        // Display all records
        for (var entry : attendance.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


    }
}

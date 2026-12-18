package Lession_25_CollectionsFrameworkExample;

//HashMap is a Java collection that stores data in key-value pairs.

/*
*
* Important characteristics:
    - Keys must be unique.
    - Values can be duplicated.
    - Allows one null key and multiple null values.
    - Does not guarantee insertion order.
    - Provides efficient key-based lookup on average.
*
* */


//bank account management system
/*
*Imagine a bank needs to store customer account numbers
* and their corresponding customer names.
*
* */

import java.util.HashMap;

public class Lession_25_HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> customers = new HashMap<>();

        //Add customer details
        customers.put(1006, "Romio");
        customers.put(1001, "John");
        customers.put(1005, "Ronaldino");
        customers.put(1002, "Rahul");
        customers.put(1004, "Ronald");
        customers.put(1003, "Johnathan");

        System.out.println("Customers: " + customers);

        //Access customer using account number
        System.out.println("Account Number 1002: " + customers.get(1002));

        //Update customer name
        System.out.println("Update customer 1002: " + customers.put(1002, "Rahul Chauhan"));

        //check whether account exists
        System.out.println("Account number 1004 exist? "+ customers.containsKey(1004));

        //Remove customer
        System.out.println("Remove customer 1004: " + customers.remove(1004));

        System.out.println("Updated customer: " + customers);

        System.out.println("Total customers: " + customers.size());

        //Returns all keys
        System.out.println("Return all keys: " + customers.keySet());

        //Returns all values
        System.out.println("Return all values: " + customers.values());

        iterateCustomers(customers);

    }

    public static void iterateCustomers(HashMap<Integer, String> customers) {

        System.out.println("\nFrom iterateCusters method: ");

        for (var entry : customers.entrySet()) {

            System.out.println(
                    entry.getKey() + " : " + entry.getValue()
            );

        }
    }
}



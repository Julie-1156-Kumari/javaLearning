package Lession_25_CollectionsFrameworkExample;

//TreeMap stores data in key-value pairs, just like HashMap.
//The difference is that TreeMap automatically sorts entries by their keys.

/*
*
* Characteristics:
    - Keys must be unique.
    - Values can be duplicated.
    - Keys are sorted in ascending order by default.
    - Does not allow null keys with natural ordering.
    - Allows null values.
    - Implements the NavigableMap interface.
*
* */


//inventory management system

/*
*
* Imagine a warehouse stores products using product IDs.
* We want to store product IDs and names, automatically sorted by product ID.
*
* */

import java.util.TreeMap;

public class Lession_25_TreeMapExample {

    public static void main(String[] args) {

        TreeMap<Integer, String> products = new TreeMap<>();

        //Add products
        products.put(100, "UPS");
        products.put(105, "Laptop");
        products.put(102, "Keyboard");
        products.put(104, "Monitor");
        products.put(101, "Mouse");
        products.put(103, "Printer");

        System.out.println("Products: " + products);

        //Retrieve a product
        System.out.println("Product 103: " + products.get(103));

        //Get first and Last Keys
        System.out.println("Frist Product ID: " + products.firstKey());
        System.out.println("Last Product ID: " + products.lastKey());

        //Get first and Last Value
        System.out.println("First Product Value: " + products.firstEntry());
        System.out.println("Last Product Value: " + products.lastEntry());

        //find the smallest key greater than or equal to 103
        System.out.println("Ceiling: " +  products.ceilingEntry(103));

        //Remove a product
        products.remove(102);

        System.out.println("Updated Products: " + products);
    }
}

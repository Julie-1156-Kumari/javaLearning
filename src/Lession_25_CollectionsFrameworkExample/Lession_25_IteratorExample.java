package Lession_25_CollectionsFrameworkExample;

//Java provides Iterator and ListIterator for traversing collections
//Iterator is an interface used to access elements of a collection one by one.
/*
*
* It provides three important methods:
    Method	                Purpose
    hasNext()	            Checks whether another element exists
    next()	                Returns the next element
    remove()	            Removes the current element safely
*
* */

//a library book inventory system
/*
*
*Imagine a library has a list of books.
* We need to go through each book, display its name, and remove books that are no longer available.
*
* */

import java.util.ArrayList;
import java.util.Iterator;

public class Lession_25_IteratorExample {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>();

        books.add("Java");
        books.add("Python");
        books.add("SQL");
        books.add("Spring Boot");

        //Create Iterater
        Iterator<String> iterator = books.iterator();

        //traverse and display books
        while (iterator.hasNext()) {

            String book = iterator.next();
            System.out.println(book);

            //Remove SQL safely
            if(book.equals("SQL")){
                iterator.remove();
            }

            //Important: When traversing a collection, don't directly call books.remove(book) inside an enhanced for loop.
            // This can cause ConcurrentModificationException. Use iterator.remove() for safe removal through the iterator.

        }

        System.out.println("Update books: " + books);
    }
}


/*
* Notes:
* Iterator is useful for traversing collections.
* Works with Set
* Works with List
* Remove elements
* Forward traversal
*
* */
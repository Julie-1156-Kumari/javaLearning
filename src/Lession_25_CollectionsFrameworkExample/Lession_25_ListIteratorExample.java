package Lession_25_CollectionsFrameworkExample;

//ListIterator is an advanced iterator specifically for lists, such as ArrayList and LinkedList
//Unlike Iterator, it can move both forward and backward.
//It also allows adding, replacing, and removing elements during traversal.

/*
*
* Important methods:
    Method	            Purpose
    hasNext()	        Checks next element
    next()	            Moves forward
    hasPrevious()	    Checks previous element
    previous()	        Moves backward
    add()	            Adds an element
    set()	            Replaces current element
    remove()	        Removes current element
*
* */


import java.util.ArrayList;
import java.util.ListIterator;

public class Lession_25_ListIteratorExample {

    public static void main(String[] args) {

        ArrayList<String> tasks = new ArrayList<>();

        tasks.add("Login");
        tasks.add("Check Email");
        tasks.add("Logout");

        ListIterator<String> iterator = tasks.listIterator();

        //Forward traversal
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }

        // Backward traversal
        System.out.println("\nBackward Traversal:");

        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}


/*
* Notes: ListIterator is useful when you need forward/backward traversal and list modification.
*
* Forward traversal
* Backward traversal
* Remove elements
* Add elements
* Replace elements
* Not Work with Set
* Works with List
*
* */
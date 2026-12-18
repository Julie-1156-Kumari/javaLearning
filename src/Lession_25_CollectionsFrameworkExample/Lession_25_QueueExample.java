
package Lession_25_CollectionsFrameworkExample;

import java.util.LinkedList;
import java.util.Queue;

public class Lession_25_QueueExample {
    public static void main(String[] args) {

        Queue<String> patients = new LinkedList<>();

        // Patients arrive
        patients.offer("Rahul");
        patients.offer("Priya");
        patients.offer("Amit");

        System.out.println("Waiting Patients: " + patients);

        // Check the next patient
        System.out.println("Next Patient: " + patients.peek());

        // Treat patients
        System.out.println("Treating: " + patients.poll());
        System.out.println("Treating: " + patients.poll());

        System.out.println("Remaining Patients: " + patients);
    }
}


/*
*
* Important Queue methods
    Method	    Purpose
    offer()	    Adds an element
    poll()	    Retrieves and removes the front element; returns null if empty
    peek()	    Retrieves the front element without removing it; returns null if empty
    add()	    Adds an element; may throw an exception if it cannot be added
    remove()	Removes the front element; throws an exception if empty
    element()	Retrieves the front element; throws an exception if empty

    Remember:
    - peek() looks at the next patient.
    - poll() takes the next patient out of the waiting queue.
* */
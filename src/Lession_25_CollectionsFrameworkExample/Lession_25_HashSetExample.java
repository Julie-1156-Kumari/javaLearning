package Lession_25_CollectionsFrameworkExample;

import java.util.HashSet;

public class Lession_25_HashSetExample {
    public static void main(String[] args) {

        HashSet<String> attendees = new HashSet<>();

        //Register attendees
        attendees.add("Rahul");
        attendees.add("Priya");
        attendees.add("Amit");
        attendees.add("Rahul"); // Duplicate

        System.out.println("Registered Attendees: " + attendees);

        //check registration
        System.out.println("Is Priya registered? " + attendees.contains("Priya"));

        //Remove an attendee
        System.out.println("Remove an attendee: " + attendees.remove("Amit"));

        //Updated list
        System.out.println("Updated Attendees: " + attendees);

        //Total attendees
        System.out.println("Total Attendees: " + attendees.size());

    }
}

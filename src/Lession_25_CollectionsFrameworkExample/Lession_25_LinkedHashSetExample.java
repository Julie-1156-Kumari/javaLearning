package Lession_25_CollectionsFrameworkExample;

//LinkedHashSet is an implementation of Java's Set interface.
//LinkedHashSet maintains insertion order

import java.util.LinkedHashSet;

//website tracking the pages a customer visits

public class Lession_25_LinkedHashSetExample {
    public static void main(String[] args) {

        LinkedHashSet<String> vistedPages = new LinkedHashSet<>();

        //Customer visits pages
        vistedPages.add("Home");
        vistedPages.add("Products");
        vistedPages.add("About");
        vistedPages.add("Products"); //Duplicate
        vistedPages.add("Contact");

        System.out.println("Visted Pages: " + vistedPages);

        //check whether a page was visited
        System.out.println("Visited Home? " +  vistedPages.contains("Home"));

        //Remove a page
        vistedPages.remove("About");

        //updated visted pages
        System.out.println("Updated Visted Pages: " + vistedPages);

        //Total size
        System.out.println("Total Visted Pages: " + vistedPages.size());

    }
}

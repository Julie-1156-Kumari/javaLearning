package Lession_25_CollectionsFrameworkExample;

import java.util.ArrayList;

public class Lession_25_ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();

        //Adding books
        books.add("Not give a fu..k");
        books.add("Alchemist");
        books.add("Harry Potter");
        books.add("Dopamine");

        //Display books
        System.out.println("Books: " + books);

        //Access a book
        System.out.println("First book: "+ books.get(0));

        //Remove a book
        books.remove("Not give a fu..k");
        System.out.println("Updated books list: " + books);

        //Update list
        System.out.println("\n Update index-1 book: " + books.set(1, "MySQL"));
        System.out.println("Updated books list: " + books);

        //Total books
        System.out.println("\n Total Books: " + books.size());

        //Remove last book from the list
        System.out.println("\n Last book: "+ books.get(books.size() - 1));

        //Check whether an element exists
        System.out.println("\n Check a book form the list: " + books.contains("Alchemist"));

        //Removes all elements
        books.clear();
        System.out.println("Books: " + books);

    }
}

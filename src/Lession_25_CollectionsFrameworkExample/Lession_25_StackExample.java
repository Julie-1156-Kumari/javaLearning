
package Lession_25_CollectionsFrameworkExample;

import java.util.ArrayDeque;
import java.util.Deque;

public class Lession_25_StackExample {
    public static void main(String[] args) {

        Deque<String> actions = new ArrayDeque<>();

        actions.push("Write a document");
        actions.push("Change the title");
        actions.push("Add an image");

        System.out.println("Current action: " + actions.peek());

        System.out.println("Undo: " + actions.pop());

        System.out.println("After undo: " + actions.peek());

        System.out.println("All remaining actions: " + actions);
    }
}

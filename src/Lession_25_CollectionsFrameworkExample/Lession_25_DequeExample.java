
package Lession_25_CollectionsFrameworkExample;

import java.util.ArrayDeque;
import java.util.Deque;

public class Lession_25_DequeExample {

    public static void main(String[] args) {

        Deque<String> backStack = new ArrayDeque<>();
        Deque<String> forwardStack = new ArrayDeque<>();

        String currentPage = "Google";

        // Navigate to YouTube
        backStack.push(currentPage);
        currentPage = "YouTube";
        forwardStack.clear();

        // Navigate to GitHub
        backStack.push(currentPage);
        currentPage = "GitHub";
        forwardStack.clear();

        System.out.println("Current page: " + currentPage);

        // Press Back
        forwardStack.push(currentPage);
        currentPage = backStack.pop();

        System.out.println("After Back: " + currentPage);

        // Press Forward
        backStack.push(currentPage);
        currentPage = forwardStack.pop();

        System.out.println("After Forward: " + currentPage);
    }
}

package Lession_25_CollectionsFrameworkExample;

//TreeSet is an implementation of Java's NavigableSet interface,
// which extends SortedSet and Set

/*
*
* Its characteristics:
    - Does not allow duplicate elements.
    - Automatically sorts elements in ascending order by default.
    - Does not allow null elements when using natural ordering.
    - Automatically grows and shrinks.
*
*
* */

import java.util.TreeSet;

//online examination system
//Imagine students have different examination scores.
//We want to store unique scores and automatically arrange them in ascending order.

public class Lession_25_TreeSetExample {
    public static void main(String[] args) {

        TreeSet<Integer> examScores = new TreeSet<>();

        examScores.add(85);
        examScores.add(65);
        examScores.add(95);
        examScores.add(75);
        examScores.add(95); // Duplicate

        System.out.println("Exam Scores: " + examScores);

        //Get the Lowest and Highest scores
        System.out.println("Lowest Score: " + examScores.first());

        System.out.println("Highest Score: " + examScores.last());

        //Find a score greater than or equal to 75
        //Smallest element greater than or equal to value
        System.out.println("Sore Ceiling: " + examScores.ceiling(75));

        //Remove a score
        System.out.println("Remove: " + examScores.remove(65));

        //find a score less than or equal to 75
        //Largest element less than or equal to value
        System.out.println("Score floor: " + examScores.floor(75));

        //updated scores
        System.out.println("Updated Scores: " + examScores);

    }
}

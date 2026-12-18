
package Lession_25_CollectionsFrameworkExample;

import java.util.PriorityQueue;

public class Lession_25_PriorityQueueExample {
    public static void main(String[] args) {

        PriorityQueue<Integer> patients = new PriorityQueue<>();

        // Add patient priorities
        patients.offer(3);
        patients.offer(1);
        patients.offer(2);
        patients.offer(1);

        System.out.println("Next Priority: " + patients.peek());

        // Process patients by priority
        while (!patients.isEmpty()) {
            System.out.println("Treating Priority: " + patients.poll());
        }
    }
}

/*
*
* Notice that PriorityQueue automatically places the smallest number first.

  Important: PriorityQueue does not guarantee that its entire printed or iterated contents will be sorted.
    Elements are retrieved in priority order when using poll().
*
* */
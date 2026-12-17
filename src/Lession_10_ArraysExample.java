public class Lession_10_ArraysExample {
    public static void main(String[] args) {
        int[] marks = {85, 90, 78, 95, 88};

        System.out.println("Student Marks");

        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        System.out.println("-------------");
        System.out.println("Use a loop to display array values \n");
        int[] marks1 = {85, 90, 78, 95, 88};

        for (int i = 0; i < marks1.length; i++) {

            System.out.println("Student " + (i + 1) + ": " + marks1[i]);
        }
    }
}

public class Lession_09_BreakContinueExample {
    public static void main(String[] args) {
        System.out.println("Break");
        //Break
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }

        System.out.println("--------------------");
        System.out.println("Continue \n");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }

        System.out.println("---------Real-world example---------");
        System.out.println("processing employee records \n");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Skipping invalid employee");
                continue;
            }
            System.out.println("Processing employee " + i);
        }
    }
}

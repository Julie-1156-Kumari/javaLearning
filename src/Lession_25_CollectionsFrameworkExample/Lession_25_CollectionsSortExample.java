
package Lession_25_CollectionsFrameworkExample;

import java.util.ArrayList;
import java.util.Collections;

//Collections.sort() sorts a List in ascending order

public class Lession_25_CollectionsSortExample {
    public static void main(String[] args) {

        ArrayList<Integer> orderAmounts = new ArrayList<>();

        orderAmounts.add(2500);
        orderAmounts.add(1000);
        orderAmounts.add(5000);
        orderAmounts.add(1500);

        System.out.println("Before Sorting: " + orderAmounts);

        Collections.sort(orderAmounts);

        System.out.println("After Sorting: " + orderAmounts);


        //Collections.sort() – Descending order

        Collections.sort(orderAmounts, Collections.reverseOrder());

        System.out.println(orderAmounts);

        //List.sort() – Modern approach
        orderAmounts.sort(null);//Here, null means use the elements' natural ordering
        System.out.println(orderAmounts);

        orderAmounts.sort(Collections.reverseOrder());// For descending order:
        System.out.println(orderAmounts);

    }
}

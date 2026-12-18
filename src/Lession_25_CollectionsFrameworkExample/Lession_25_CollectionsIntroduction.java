package Lession_25_CollectionsFrameworkExample;

import java.util.ArrayList;

public class Lession_25_CollectionsIntroduction {
    public static void main(String[] args) {

        ArrayList<String> products = new ArrayList<String>();

        products.add("Laptop");
        products.add("Iphone");
        products.add("Tablet");
        products.add("Android");
        products.add("Mouse");
        products.add("Keyboard");

        System.out.println("Products: " + products);
        System.out.println("Total Products: " + products.size());

    }
}

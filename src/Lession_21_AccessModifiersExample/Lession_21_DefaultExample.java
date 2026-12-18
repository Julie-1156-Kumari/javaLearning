package Lession_21_AccessModifiersExample;

/* Default Access Modifier
* When you don't write any access modifier (public, private, or protected),
* Java uses default access, also called package-private.
    It means:
    - Accessible within the same package.
    - Not accessible from a different package.
*
*/


class DefaultExampleBook {

    String shelfLocation = "Section A - Shelf 5";

    void displayShelfLocation() {
        System.out.println("Book Location: " + shelfLocation);
    }
}

public class Lession_21_DefaultExample {

    public static void main(String[] args) {

        DefaultExampleBook book = new DefaultExampleBook();

        System.out.println(book.shelfLocation);

        book.displayShelfLocation();
    }
}



/*
* Understand the code
    - DefaultExampleBook has no access modifier.
    - shelfLocation has no access modifier.
    - displayShelfLocation() has no access modifier.
    - Because these classes are in the same package, the main method can access them.
*/
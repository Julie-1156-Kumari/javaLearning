/*
* Method overriding happens when a child class provides its own implementation of a method that
*  it inherits from its parent class.
* In simple words: the parent class has a method, but the child class changes how that method behaves.
*
* Imagine a parent class called Animal.
* Every animal makes a sound, but different animals make different sounds:
    - Dog → Barks
    - Cat → Meows
    - Cow → Moos
* We can use method overriding to implement this.
*/


class Animal {

    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Cat meows");
    }
}

public class Lession_17_MethodOverridingExample {

    public static void main(String[] args) {

        Animal animal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();

        animal.makeSound();
        dog.makeSound();
        cat.makeSound();
    }
}


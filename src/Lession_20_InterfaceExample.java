/*
* An interface is like a contract that tells a class which methods it must implement.

    Think about a payment application:
    - UPI payment must have a payment process.
    - Credit card payment must have a payment process.
    - Net banking must have a payment process.
    All payment types follow the same contract, but each implements the payment differently.
*
* Important: Interface methods declared without a body are implicitly public abstract.
* Therefore, the implementing method must be public.
*/


interface Payment2 {
    void processPayment();
}

class UPIPayment2 implements Payment2 {
    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment...");
    }
}

class CreditCardPayment2 implements Payment2 {
    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment...");
    }
}

public class Lession_20_InterfaceExample {

    public static void main(String[] args) {

        Payment2 payment;

        payment = new UPIPayment2();
        payment.processPayment();

        payment = new CreditCardPayment2();
        payment.processPayment();

        System.out.println("\n");
        System.out.println("-----------Camera------------");
        Camera camera;
        camera = new Smartphone();
        camera.takePhoto();

        System.out.println("-----------Music Player------------");
        MusicPlayer musicPlayer;
        musicPlayer = new Smartphone();
        musicPlayer.playMusic();

    }
}


/*
* Can one class implement multiple interfaces?
* Yes! This is one of the biggest advantages of interfaces.*
*
*/

interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class Smartphone implements Camera, MusicPlayer {

    @Override
    public void takePhoto() {
        System.out.println("Taking photo");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music");
    }
}

/*
* Abstract class vs Interface
    Abstract class	                         Interface
    Uses abstract class	                     Uses interface
    Child uses extends	                     Class uses implements
    Can have constructors	                 Cannot have constructors
    Can have instance variables	             Fields are implicitly public static final
    A class can extend only one class	     A class can implement multiple interfaces
*
* Modern Java interfaces can also have default and static methods with implementations.
* We'll explore those later.
*/
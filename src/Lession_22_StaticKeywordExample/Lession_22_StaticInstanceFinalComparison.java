package Lession_22_StaticKeywordExample;


public class Lession_22_StaticInstanceFinalComparison {

    public static void main(String[] args) {

        Subscription user1 = new Subscription("Rahul", 101);
        Subscription user2 = new Subscription("Priya", 102);

        user1.displayDetails();
        user2.displayDetails();

        System.out.println("Total Subscriptions: " +
                Subscription.totalSubscriptions);

        Subscription.displayPlatformName();
    }
}

class Subscription {

    // static final: shared constant
    static final String PLATFORM_NAME = "StreamHub";

    // static: shared variable
    static int totalSubscriptions = 0;

    // instance: each object has its own value
    String subscriberName;

    // final instance variable: assigned once per object
    final int subscriptionId;

    Subscription(String subscriberName, int subscriptionId) {

        this.subscriberName = subscriberName;
        this.subscriptionId = subscriptionId;

        totalSubscriptions++;
    }

    // Instance method
    void displayDetails() {
        System.out.println("\nSubscriber: " + subscriberName);
        System.out.println("Subscription ID: " + subscriptionId);
        System.out.println("Platform: " + PLATFORM_NAME);
    }

    // Static method
    static void displayPlatformName() {
        System.out.println("\nPlatform Name: " + PLATFORM_NAME);
        System.out.println("Total Subscribers: " + totalSubscriptions);
    }
}

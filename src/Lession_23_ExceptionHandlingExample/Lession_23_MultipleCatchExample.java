package Lession_23_ExceptionHandlingExample;

//Multiple Catch Block


public class Lession_23_MultipleCatchExample {

    public static void main(String[] args) {

        int[] availableSeats = {10, 20, 30};

        int seatIndex = 5;
        int numberOfPeople = 0;

        try {

            int seats = availableSeats[seatIndex];

            int seatsPerPerson = seats / numberOfPeople;

            System.out.println("Seats per person: " + seatsPerPerson);

        } catch (ArithmeticException e) {

            System.out.println("Error: Cannot divide by zero.");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Error: Invalid seat selection.");

        }

        System.out.println("Ticket booking process completed.");
    }
}

/*
*ArrayIndexOutOfBoundsException ->	Accessing an invalid array index
*/
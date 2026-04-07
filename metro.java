import java.util.Scanner;

// Class for Metro Booking
class MetroBooking {
    String passengerName;
    String source;
    String destination;
    int distance;
    double fare;

    // Method to get details
    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        passengerName = sc.nextLine();

        System.out.print("Enter Source Station: ");
        source = sc.nextLine();

        System.out.print("Enter Destination Station: ");
        destination = sc.nextLine();

        System.out.print("Enter Distance (in km): ");
        distance = sc.nextInt();
    }

    // Method to calculate fare
    void calculateFare() {
        fare = distance * 5; // ₹5 per km
    }

    // Method to display ticket
    void displayTicket() {
        System.out.println("\n----- METRO TICKET -----");
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("From           : " + source);
        System.out.println("To             : " + destination);
        System.out.println("Distance       : " + distance + " km");
        System.out.println("Total Fare     : ₹" + fare);
        System.out.println("------------------------");
    }
}

// Main Class
public class metro{
    public static void main(String[] args) {

        // Creating object
        MetroBooking m1 = new MetroBooking();

        // Calling methods
        m1.getDetails();
        m1.calculateFare();
        m1.displayTicket();
    }
}
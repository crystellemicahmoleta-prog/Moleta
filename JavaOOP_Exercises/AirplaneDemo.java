import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Airplane {
    private String flightNumber;
    private String destination;
    private LocalDateTime departureTime;
    private boolean delayed;
    private LocalDateTime newDepartureTime;

    // Constructor
    public Airplane(String flightNumber, String destination, LocalDateTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayed = false;
        this.newDepartureTime = departureTime;
    }

    // Method to delay the flight
    public void delayFlight(int minutes) {
        delayed = true;
        newDepartureTime = departureTime.plusMinutes(minutes);
        System.out.println("Flight " + flightNumber + " delayed by " + minutes + " minutes.");
    }

    // Method to check if the flight is delayed
    public boolean isDelayed() {
        return delayed;
    }

    // Method to get flight status
    public String getFlightStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(newDepartureTime)) {
            return delayed ? "Delayed" : "On Time";
        } else {
            return "Departed";
        }
    }

    // Print flight details
    public void printFlightDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Scheduled Departure: " + departureTime.format(formatter));
        if (delayed) {
            System.out.println("New Departure Time: " + newDepartureTime.format(formatter));
        }
        System.out.println("Status: " + getFlightStatus());
    }

    public static void main(String[] args) {
        // Example departure time: Now + 2 hours
        LocalDateTime departure = LocalDateTime.now().plusHours(2);
        Airplane plane = new Airplane("AB123", "New York", departure);

        plane.printFlightDetails();
        System.out.println();

        // Delay flight by 30 minutes
        plane.delayFlight(30);
        plane.printFlightDetails();
    }
}
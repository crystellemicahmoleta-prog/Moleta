import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Base Reservation class
class Reservation {
    protected String reservationId;
    protected String customerName;
    protected LocalDate date;
    protected boolean isActive;

    public Reservation(String reservationId, String customerName, LocalDate date) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.date = date;
        this.isActive = true; // By default, reservation is active
    }

    // Method to check reservation status
    public String getStatus() {
        return isActive ? "Active" : "Cancelled";
    }

    // Method to cancel reservation
    public void cancelReservation() {
        isActive = false;
        System.out.println("Reservation " + reservationId + " has been cancelled.");
    }

    // Method to modify reservation date
    public void modifyDate(LocalDate newDate) {
        this.date = newDate;
        System.out.println("Reservation " + reservationId + " date updated to " + date);
    }

    public void displayDetails() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Date: " + date.format(fmt));
        System.out.println("Status: " + getStatus());
    }
}

// ResortReservation subclass
class ResortReservation extends Reservation {
    private int roomNumber;

    public ResortReservation(String reservationId, String customerName, LocalDate date, int roomNumber) {
        super(reservationId, customerName, date);
        this.roomNumber = roomNumber;
    }

    // Modify room number
    public void modifyRoomNumber(int newRoomNumber) {
        this.roomNumber = newRoomNumber;
        System.out.println("Resort reservation " + reservationId + " room number updated to " + roomNumber);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Room Number: " + roomNumber);
    }
}

// RailwayReservation subclass
class RailwayReservation extends Reservation {
    private String seatNumber;

    public RailwayReservation(String reservationId, String customerName, LocalDate date, String seatNumber) {
        super(reservationId, customerName, date);
        this.seatNumber = seatNumber;
    }

    // Modify seat number
    public void modifySeatNumber(String newSeatNumber) {
        this.seatNumber = newSeatNumber;
        System.out.println("Railway reservation " + reservationId + " seat number updated to " + seatNumber);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Seat Number: " + seatNumber);
    }
}

// Demo
public class ReservationDemo {
    public static void main(String[] args) {
        ResortReservation resortRes = new ResortReservation("RR1001", "Alice", LocalDate.of(2025, 12, 24), 305);
        RailwayReservation railRes = new RailwayReservation("RL2002", "Bob", LocalDate.of(2025, 12, 25), "A17");

        System.out.println("Resort Reservation Details:");
        resortRes.displayDetails();
        resortRes.modifyRoomNumber(307);
        resortRes.modifyDate(LocalDate.of(2025, 12, 26));
        resortRes.cancelReservation();
        resortRes.displayDetails();

        System.out.println("\nRailway Reservation Details:");
        railRes.displayDetails();
        railRes.modifySeatNumber("B22");
        railRes.modifyDate(LocalDate.of(2025, 12, 27));
        railRes.displayDetails();
    }
}
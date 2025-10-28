import java.util.*;

class Flight {
    private String flightNumber;
    private String destination;

    public Flight(String flightNumber, String destination) {
        this.flightNumber = flightNumber;
        this.destination = destination;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDestination() { return destination; }

    public String toString() {
        return "Flight " + flightNumber + " to " + destination;
    }
}

class Hotel {
    private String hotelName;
    private String city;

    public Hotel(String hotelName, String city) {
        this.hotelName = hotelName;
        this.city = city;
    }

    public String getHotelName() { return hotelName; }
    public String getCity() { return city; }

    public String toString() {
        return hotelName + " in " + city;
    }
}

class Reservation {
    private String id;
    private String type; // "Flight" or "Hotel"
    private String details;

    public Reservation(String id, String type, String details) {
        this.id = id;
        this.type = type;
        this.details = details;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String toString() { return type + " Reservation [" + id + "]: " + details; }
}

class TravelService {
    private List<Flight> flights = new ArrayList<>();
    private List<Hotel> hotels = new ArrayList<>();
    private Map<String, Reservation> reservations = new HashMap<>();
    private int reservationCounter = 1;

    public TravelService() {
        // Sample data
        flights.add(new Flight("AB123", "New York"));
        flights.add(new Flight("CD456", "London"));
        flights.add(new Flight("EF789", "Tokyo"));

        hotels.add(new Hotel("Grand Palace", "New York"));
        hotels.add(new Hotel("London Suites", "London"));
        hotels.add(new Hotel("Tokyo Inn", "Tokyo"));
    }

    // Methods to search for flights by destination
    public List<Flight> searchFlights(String destination) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDestination().equalsIgnoreCase(destination)) {
                result.add(f);
            }
        }
        return result;
    }

    // Methods to search for hotels by city
    public List<Hotel> searchHotels(String city) {
        List<Hotel> result = new ArrayList<>();
        for (Hotel h : hotels) {
            if (h.getCity().equalsIgnoreCase(city)) {
                result.add(h);
            }
        }
        return result;
    }

    // Book a flight
    public String bookFlight(String flightNumber) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                String id = "F" + reservationCounter++;
                reservations.put(id, new Reservation(id, "Flight", f.toString()));
                System.out.println("Flight booked. Reservation ID: " + id);
                return id;
            }
        }
        System.out.println("Flight not found.");
        return null;
    }

    // Book a hotel
    public String bookHotel(String hotelName) {
        for (Hotel h : hotels) {
            if (h.getHotelName().equalsIgnoreCase(hotelName)) {
                String id = "H" + reservationCounter++;
                reservations.put(id, new Reservation(id, "Hotel", h.toString()));
                System.out.println("Hotel booked. Reservation ID: " + id);
                return id;
            }
        }
        System.out.println("Hotel not found.");
        return null;
    }

    // Cancel reservation
    public void cancelReservation(String reservationId) {
        if (reservations.containsKey(reservationId)) {
            Reservation res = reservations.remove(reservationId);
            System.out.println("Cancelled: " + res);
        } else {
            System.out.println("Reservation ID not found.");
        }
    }

    // Print all reservations
    public void printReservations() {
        System.out.println("Current Reservations:");
        for (Reservation res : reservations.values()) {
            System.out.println(res);
        }
    }

    public static void main(String[] args) {
        TravelService service = new TravelService();

        System.out.println("Searching for flights to London:");
        for (Flight f : service.searchFlights("London")) {
            System.out.println(f);
        }

        System.out.println("\nSearching for hotels in Tokyo:");
        for (Hotel h : service.searchHotels("Tokyo")) {
            System.out.println(h);
        }

        String flightRes = service.bookFlight("CD456");
        String hotelRes = service.bookHotel("Tokyo Inn");

        service.printReservations();

        service.cancelReservation(flightRes);
        service.printReservations();
    }
}
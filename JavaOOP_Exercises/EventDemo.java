import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Base Event class
class Event {
    protected String eventName;
    protected LocalDateTime eventDate;
    protected String location;

    public Event(String eventName, LocalDateTime eventDate, String location) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.location = location;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public String getLocation() {
        return location;
    }

    // Check for schedule conflict with another event (same location and overlapping date)
    public boolean conflictsWith(Event other) {
        return this.location.equalsIgnoreCase(other.location) && this.eventDate.equals(other.eventDate);
    }

    public void displayDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("Event: " + eventName);
        System.out.println("Date: " + eventDate.format(formatter));
        System.out.println("Location: " + location);
    }
}

// Seminar subclass
class Seminar extends Event {
    private int numberOfSpeakers;

    public Seminar(String eventName, LocalDateTime eventDate, String location, int numberOfSpeakers) {
        super(eventName, eventDate, location);
        this.numberOfSpeakers = numberOfSpeakers;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Speakers: " + numberOfSpeakers);
    }
}

// MusicalPerformance subclass
class MusicalPerformance extends Event {
    private List<String> performers;

    public MusicalPerformance(String eventName, LocalDateTime eventDate, String location, List<String> performers) {
        super(eventName, eventDate, location);
        this.performers = new ArrayList<>(performers);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Performers: " + String.join(", ", performers));
    }
}

// Demo class
public class EventDemo {
    // Utility method to check for conflicts in a list of events
    public static void checkForConflicts(List<Event> events) {
        boolean found = false;
        for (int i = 0; i < events.size(); i++) {
            for (int j = i + 1; j < events.size(); j++) {
                if (events.get(i).conflictsWith(events.get(j))) {
                    System.out.println("Conflict detected between:");
                    events.get(i).displayDetails();
                    System.out.println("AND");
                    events.get(j).displayDetails();
                    System.out.println();
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No event schedule conflicts found.");
        }
    }

    public static void main(String[] args) {
        List<Event> eventList = new ArrayList<>();

        Seminar seminar = new Seminar("AI Seminar",
                LocalDateTime.of(2025, 11, 5, 10, 0), "Main Hall", 4);
        MusicalPerformance concert = new MusicalPerformance("Jazz Night",
                LocalDateTime.of(2025, 11, 5, 20, 0), "Concert Hall",
                List.of("The Jazz Trio", "Sax Masters"));
        Seminar seminar2 = new Seminar("Cloud Conference",
                LocalDateTime.of(2025, 11, 5, 10, 0), "Main Hall", 3); // Same time, same location as seminar (conflict)

        eventList.add(seminar);
        eventList.add(concert);
        eventList.add(seminar2);

        System.out.println("Event Details:\n");
        for (Event e : eventList) {
            e.displayDetails();
            System.out.println();
        }

        System.out.println("Checking for schedule conflicts:\n");
        checkForConflicts(eventList);
    }
}

public class Event {

    int eventID;
    String eventName;
    String eventDate;
    String Venue;

    Seat[] seats;
    int totalSeats;

    Event(String Venue, String eventDate, String eventName, int eventID, int totalSeats) {

        this.Venue = Venue;
        this.eventDate = eventDate;
        this.eventName = eventName;
        this.eventID = eventID;
        this.totalSeats = totalSeats;

        seats = new Seat[totalSeats];
    }

    void addSeat(Seat seat) {

        if (seat == null || seat.seatNumber <= 0) {
            System.out.println("Invalid seat");
            return;
        }

        // Check duplicate seat number
        for (int i = 0; i < seats.length; i++) {

            if (seats[i] != null &&
                    seats[i].seatNumber == seat.seatNumber) {

                System.out.println("Seat number already exists");
                return;
            }
        }

        // Add seat
        for (int i = 0; i < seats.length; i++) {

            if (seats[i] == null) {

                seats[i] = seat;

                System.out.println("Seat added successfully");
                return;
            }
        }

        System.out.println("No empty space available for another seat");
    }

    void seatDisplay() {

        for (int i = 0; i < seats.length; i++) {

            if (seats[i] != null) {
                seats[i].display();
            }
        }
    }

    int getAvailableseats() {

        int ava = 0;

        for (int i = 0; i < seats.length; i++) {

            if (seats[i] != null && !seats[i].isBooked) {
                ava++;
            }
        }

        return ava;
    }

    void displayEvent() {

        System.out.println("\n===== EVENT DETAILS =====");

        System.out.println("Event ID: " + eventID);
        System.out.println("Event name: " + eventName);
        System.out.println("Date: " + eventDate);
        System.out.println("Venue: " + Venue);
        System.out.println("Total seats: " + totalSeats);
        System.out.println("Available seats: " + getAvailableseats());

        System.out.println("\n===== SEAT DETAILS =====");

        seatDisplay();
    }
}

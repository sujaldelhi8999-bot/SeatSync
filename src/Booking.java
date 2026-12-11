
public class Booking {

    int BookingId;
    Customer customer;
    Event event;
    Seat[] bookedSeats;
    int numberOfSeats;
    double totalamount;
    boolean isCancelled;

    Booking(int bookingId, Customer customer, Event event, Seat[] bookedSeats, int numberOfSeats) {
        this.BookingId = bookingId;
        this.customer = customer;
        this.event = event;
        this.bookedSeats = bookedSeats;
        this.numberOfSeats = numberOfSeats;
        this.totalamount = 0;
        this.isCancelled = false;
    }

    void caltottalamount() {
        totalamount = 0;

        for (int i = 0; i < numberOfSeats; i++) {
            totalamount += bookedSeats[i].price;
        }
    }

    boolean confirmBooking() {

        if (isCancelled) {
            System.out.println("This booking has already been cancelled");
            return false;
        }

        if (bookedSeats == null || numberOfSeats <= 0 || numberOfSeats > bookedSeats.length) {
            System.out.println("Invalid booking details");
            return false;
        }

        for (int i = 0; i < numberOfSeats; i++) {

            if (bookedSeats[i] == null || bookedSeats[i].isBooked) {
                System.out.println("Booking failed. No seats available");
                return false;
            }
        }

        for (int i = 0; i < numberOfSeats; i++) {
            bookedSeats[i].bookSeat();
        }

        caltottalamount();

        System.out.println("Booking confirmed successfully");

        return true;
    }

    void cancelBooking() {

        if (isCancelled) {
            System.out.println("Already cancelled");
            return;
        }

        for (int i = 0; i < numberOfSeats; i++) {

            if (bookedSeats[i] != null && bookedSeats[i].isBooked) {
                bookedSeats[i].cancelBooking();
            }
        }

        isCancelled = true;

        System.out.println("Booking cancelled");
    }

    void display() {

        System.out.println("Booking ID : " + BookingId);
        System.out.println("Customer : " + customer.name);
        System.out.println("Event : " + event.eventName);
        System.out.println("Number of seats : " + numberOfSeats);

        System.out.println("Booked seats : ");

        for (int i = 0; i < numberOfSeats; i++) {

            if (bookedSeats[i] != null) {
                System.out.println("Seat number : " + bookedSeats[i].seatNumber);
            }
        }

        System.out.println("Total amount : " + totalamount);
        System.out.println("Cancelled : " + isCancelled);
    }
}

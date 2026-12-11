
public class Seat {

    int seatNumber;
    double price;
    boolean isBooked;
    String seatType;

    Seat(int seatNumber, String seatType, double price) {

        if (seatNumber <= 0) {
            System.out.println("Invalid Seat number.");
            return;
        }

        if (price <= 0) {
            System.out.println("Invalid price");
            return;
        }

        if (!seatType.equalsIgnoreCase("Regular") &&
                !seatType.equalsIgnoreCase("VIP") &&
                !seatType.equalsIgnoreCase("Premium")) {

            System.out.println("Invalid seat type");
            return;
        }

        this.seatNumber = seatNumber;
        this.price = price;
        this.isBooked = false;
        this.seatType = seatType;
    }

    void bookSeat() {

        if (!isBooked) {
            isBooked = true;
            System.out.println("Successfully booked");
        }
        else {
            System.out.println("Sorry, seat is already booked");
        }
    }

    void cancelBooking() {

        if (isBooked) {
            isBooked = false;
            System.out.println("Booking cancelled");
        }
        else {
            System.out.println("This seat is not booked yet");
        }
    }

    void checkavailability() {

        if (isBooked) {
            System.out.println("Seat is not available");
        }
        else {
            System.out.println("Seat is available");
        }
    }

    void updateprice(double newprice) {

        if (newprice > 0) {
            price = newprice;
            System.out.println("Updated to: " + newprice);
        }
        else {
            System.out.println("Invalid price to update");
        }
    }

    void display() {

        System.out.println("Seat no: " + seatNumber);
        System.out.println("Price: " + price);
        System.out.println("Is booked: " + isBooked);
        System.out.println("Seat type: " + seatType);
    }

    public static void main(String[] args) {

        Seat s1 = new Seat(1, "VIP", 200);

        s1.display();

        s1.checkavailability();

        s1.bookSeat();
        s1.bookSeat();

        s1.checkavailability();

        s1.cancelBooking();
        s1.cancelBooking();

        s1.updateprice(250);
        s1.updateprice(-100);

        s1.display();
    }
}

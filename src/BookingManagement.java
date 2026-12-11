
public class BookingManagement {

    Event[] events;
    Customer[] customers;
    Booking[] bookings;

    int totalEvents;
    int totalCustomer;
    int totalBookings;

    BookingManagement() {

        events = new Event[100];
        customers = new Customer[100];
        bookings = new Booking[500];

        totalEvents = 0;
        totalBookings = 0;
        totalCustomer = 0;
    }

    void addEvent(Event newevent) {

        if (newevent == null) {
            System.out.println("Invalid event");
            return;
        }

        if (totalEvents >= events.length) {
            System.out.println("Event storage is full");
            return;
        }

        for (int i = 0; i < totalEvents; i++) {
            if (events[i].eventID == newevent.eventID) {
                System.out.println("Event id already exists");
                return;
            }
        }

        events[totalEvents] = newevent;
        totalEvents++;

        System.out.println("Event added");
    }

    void addCustomer(Customer newcust) {

        if (newcust == null) {
            System.out.println("Invalid customer");
            return;
        }

        if (totalCustomer >= customers.length) {
            System.out.println("Customer storage is full");
            return;
        }

        for (int i = 0; i < totalCustomer; i++) {
            if (customers[i].customerID == newcust.customerID) {
                System.out.println("Customer id already exists");
                return;
            }
        }

        customers[totalCustomer] = newcust;
        totalCustomer++;

        System.out.println("Added new customer");
    }

    void createBooking(Booking newbook) {

        if (newbook == null || newbook.customer == null || newbook.event == null) {
            System.out.println("Invalid booking details");
            return;
        }

        if (totalBookings >= bookings.length) {
            System.out.println("Booking storage is full");
            return;
        }

        for (int i = 0; i < totalBookings; i++) {
            if (bookings[i].BookingId == newbook.BookingId) {
                System.out.println("Booking id already exists");
                return;
            }
        }

        boolean customerFound = false;

        for (int i = 0; i < totalCustomer; i++) {
            if (customers[i].customerID == newbook.customer.customerID) {
                customerFound = true;
                break;
            }
        }

        if (!customerFound) {
            System.out.println("Customer not registered");
            return;
        }

        boolean eventFound = false;

        for (int i = 0; i < totalEvents; i++) {
            if (events[i].eventID == newbook.event.eventID) {
                eventFound = true;
                break;
            }
        }

        if (!eventFound) {
            System.out.println("Event not registered");
            return;
        }

        boolean result = newbook.confirmBooking();

        if (result) {

            bookings[totalBookings] = newbook;
            totalBookings++;

            System.out.println("Booking added to system");
        }
        else {
            System.out.println("Booking could not be created");
        }
    }

    void cancelBooking(int bookingId) {

        for (int i = 0; i < totalBookings; i++) {

            if (bookings[i].BookingId == bookingId) {
                bookings[i].cancelBooking();
                return;
            }
        }

        System.out.println("Booking not found");
    }

    void searchBooking(int bookingId) {

        for (int i = 0; i < totalBookings; i++) {

            if (bookings[i].BookingId == bookingId) {
                bookings[i].display();
                return;
            }
        }

        System.out.println("Booking not found");
    }

    void displayAllBookings() {

        if (totalBookings == 0) {
            System.out.println("No bookings available");
            return;
        }

        for (int i = 0; i < totalBookings; i++) {
            bookings[i].display();
        }
    }

    void displayAllEvents() {

        if (totalEvents == 0) {
            System.out.println("No events available");
            return;
        }

        for (int i = 0; i < totalEvents; i++) {
            events[i].displayEvent();
        }
    }
}

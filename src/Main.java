
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookingManagement manager = new BookingManagement();

        int choice;

        do {

            System.out.println("\n===== SEATSYNC =====");
            System.out.println("1. Add Event");
            System.out.println("2. Register Customer");
            System.out.println("3. Display All Events");
            System.out.println("4. Create Booking");
            System.out.println("5. Search Booking");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Display All Bookings");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Event ID: ");
                    int eventID = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Event Name: ");
                    String eventName = sc.nextLine();

                    System.out.print("Enter Event Date: ");
                    String eventDate = sc.nextLine();

                    System.out.print("Enter Venue: ");
                    String venue = sc.nextLine();

                    System.out.print("Enter Total Seats: ");
                    int totalSeats = sc.nextInt();

                    if (totalSeats <= 0) {
                        System.out.println("Invalid number of seats!");
                        break;
                    }

                    Event e1 = new Event(
                            venue, eventDate, eventName, eventID, totalSeats
                    );

                    for (int i = 0; i < totalSeats; i++) {

                        System.out.println("\nEnter details for Seat " + (i + 1));

                        System.out.print("Enter Seat Number: ");
                        int seatNumber = sc.nextInt();

                        System.out.print("Enter Seat Type: ");
                        String seatType = sc.next();

                        System.out.print("Enter Seat Price: ");
                        double price = sc.nextDouble();

                        Seat s1 = new Seat(seatNumber, seatType, price);

                        e1.addSeat(s1);
                    }

                    manager.addEvent(e1);

                    break;

                case 2:

                    System.out.print("Enter Customer ID: ");
                    int customerID = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    Customer c1 = new Customer(
                            customerID, name, email, contact
                    );

                    manager.addCustomer(c1);

                    break;

                case 3:

                    manager.displayAllEvents();

                    break;

                case 4:

                    System.out.print("Enter Booking ID: ");
                    int bookingID = sc.nextInt();

                    System.out.print("Enter Customer ID: ");
                    int cID = sc.nextInt();

                    System.out.print("Enter Event ID: ");
                    int eID = sc.nextInt();

                    Customer selectedCustomer = null;
                    Event selectedEvent = null;

                    // Find customer
                    for (int i = 0; i < manager.totalCustomer; i++) {

                        if (manager.customers[i].customerID == cID) {
                            selectedCustomer = manager.customers[i];
                            break;
                        }
                    }

                    // Find event
                    for (int i = 0; i < manager.totalEvents; i++) {

                        if (manager.events[i].eventID == eID) {
                            selectedEvent = manager.events[i];
                            break;
                        }
                    }

                    if (selectedCustomer == null || selectedEvent == null) {

                        System.out.println("Customer or Event not found!");
                        break;
                    }

                    System.out.print("How many seats do you want to book? ");
                    int count = sc.nextInt();

                    if (count <= 0 || count > selectedEvent.totalSeats) {

                        System.out.println("Invalid number of seats!");
                        break;
                    }

                    Seat[] selectedSeats = new Seat[count];

                    // Select seats
                    for (int i = 0; i < count; i++) {

                        boolean validSeat = false;

                        while (!validSeat) {

                            System.out.print("Enter Seat Number: ");
                            int seatNo = sc.nextInt();

                            Seat foundSeat = null;

                            // Find seat
                            for (int j = 0; j < selectedEvent.seats.length; j++) {

                                if (selectedEvent.seats[j] != null &&
                                        selectedEvent.seats[j].seatNumber == seatNo) {

                                    foundSeat = selectedEvent.seats[j];
                                    break;
                                }
                            }

                            if (foundSeat == null) {

                                System.out.println("Seat not found!");

                                continue;
                            }

                            if (foundSeat.isBooked) {

                                System.out.println("This seat is already booked!");

                                continue;
                            }

                            // Check duplicate selection
                            boolean duplicate = false;

                            for (int j = 0; j < i; j++) {

                                if (selectedSeats[j] == foundSeat) {
                                    duplicate = true;
                                    break;
                                }
                            }

                            if (duplicate) {

                                System.out.println("You have already selected this seat!");

                                continue;
                            }

                            selectedSeats[i] = foundSeat;
                            validSeat = true;
                        }
                    }

                    Booking b1 = new Booking(
                            bookingID,
                            selectedCustomer,
                            selectedEvent,
                            selectedSeats,
                            count
                    );

                    manager.createBooking(b1);

                    break;

                case 5:

                    System.out.print("Enter Booking ID: ");
                    int searchID = sc.nextInt();

                    manager.searchBooking(searchID);

                    break;

                case 6:

                    System.out.print("Enter Booking ID to cancel: ");
                    int cancelID = sc.nextInt();

                    manager.cancelBooking(cancelID);

                    break;

                case 7:

                    manager.displayAllBookings();

                    break;

                case 0:

                    System.out.println("Thank you for using SeatSync!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 0);

        sc.close();
    }
}

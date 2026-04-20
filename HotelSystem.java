import java.util.*;

public class HotelSystem {

    static List<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Initialize Rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: viewRooms(); break;
                case 2: bookRoom(); break;
                case 3: cancelBooking(); break;
                case 4: FileHandler.viewBookings(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }

    static void viewRooms() {
        for (Room r : rooms) {
            System.out.println("Room " + r.roomId + " (" + r.category + ") - " + (r.isAvailable ? "Available" : "Booked"));
        }
    }

    static void bookRoom() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter room ID: ");
        int id = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomId == id && r.isAvailable) {
                r.isAvailable = false;

                Booking booking = new Booking(name, id);
                FileHandler.saveBooking(booking);

                System.out.println("Payment Successful (Simulated)");
                System.out.println("Room booked successfully!");
                return;
            }
        }

        System.out.println("Room not available.");
    }

    static void cancelBooking() {
        System.out.print("Enter room ID to cancel: ");
        int id = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomId == id && !r.isAvailable) {
                r.isAvailable = true;
                System.out.println("Booking cancelled.");
                return;
            }
        }

        System.out.println("Invalid room ID.");
    }
}
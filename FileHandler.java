import java.io.*;

public class FileHandler {

    public static void saveBooking(Booking booking) {
        try {
            FileWriter fw = new FileWriter("bookings.txt", true);
            fw.write(booking.customerName + "," + booking.roomId + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }

    public static void viewBookings() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("bookings.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("No bookings found.");
        }
    }
}
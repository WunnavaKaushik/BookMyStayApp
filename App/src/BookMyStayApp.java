import java.util.*;

// Reservation class (confirmed booking)
class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    @Override
    public String toString() {
        return "Reservation [ID=" + reservationId +
                ", Guest=" + guestName +
                ", RoomType=" + roomType + "]";
    }
}

// Booking History (stores confirmed reservations)
class BookingHistory {
    private List<Reservation> historyList;

    public BookingHistory() {
        historyList = new ArrayList<>();
    }

    // Add confirmed booking
    public void addReservation(Reservation reservation) {
        historyList.add(reservation);
        System.out.println("Added to history: " + reservation);
    }

    // Retrieve all bookings
    public List<Reservation> getAllReservations() {
        return historyList;
    }
}

// Booking Report Service
class BookingReportService {

    // Display all bookings
    public void displayAllBookings(List<Reservation> reservations) {
        System.out.println("\n--- Booking History ---");

        if (reservations.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    // Generate summary report
    public void generateSummary(List<Reservation> reservations) {
        System.out.println("\n--- Booking Summary Report ---");

        Map<String, Integer> roomTypeCount = new HashMap<>();

        for (Reservation r : reservations) {
            roomTypeCount.put(
                    r.getRoomType(),
                    roomTypeCount.getOrDefault(r.getRoomType(), 0) + 1
            );
        }

        for (Map.Entry<String, Integer> entry : roomTypeCount.entrySet()) {
            System.out.println(entry.getKey() + " Bookings: " + entry.getValue());
        }

        System.out.println("Total Bookings: " + reservations.size());
    }
}

// Main Class
public class UseCase8BookingHistoryReport {
    public static void main(String[] args) {

        // Step 1: Booking History
        BookingHistory history = new BookingHistory();

        // Step 2: Simulated confirmed bookings (from Use Case 6)
        Reservation r1 = new Reservation("R101", "Alice", "Deluxe");
        Reservation r2 = new Reservation("R102", "Bob", "Standard");
        Reservation r3 = new Reservation("R103", "Charlie", "Suite");
        Reservation r4 = new Reservation("R104", "David", "Deluxe");

        // Step 3: Add to history (in order)
        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);
        history.addReservation(r4);

        // Step 4: Reporting
        BookingReportService reportService = new BookingReportService();

        List<Reservation> allBookings = history.getAllReservations();

        reportService.displayAllBookings(allBookings);
        reportService.generateSummary(allBookings);
    }
}
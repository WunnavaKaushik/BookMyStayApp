import java.util.*;

// Reservation class
class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;
    private String roomId;
    private boolean isActive;

    public Reservation(String reservationId, String guestName, String roomType, String roomId) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
        this.isActive = true;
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

    public String getRoomId() {
        return roomId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void cancel() {
        this.isActive = false;
    }

    @Override
    public String toString() {
        return "Reservation [ID=" + reservationId +
                ", Guest=" + guestName +
                ", RoomType=" + roomType +
                ", RoomID=" + roomId +
                ", Status=" + (isActive ? "CONFIRMED" : "CANCELLED") + "]";
    }
}

// Inventory Service
class InventoryService {
    private Map<String, Integer> inventory;

    public InventoryService() {
        inventory = new HashMap<>();
        inventory.put("Standard", 1);
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 1);
    }

    public void increment(String roomType) {
        inventory.put(roomType, inventory.get(roomType) + 1);
    }

    public void decrement(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("\nInventory Status:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// Booking History
class BookingHistory {
    private Map<String, Reservation> reservationMap;

    public BookingHistory() {
        reservationMap = new HashMap<>();
    }

    public void addReservation(Reservation r) {
        reservationMap.put(r.getReservationId(), r);
    }

    public Reservation getReservation(String id) {
        return reservationMap.get(id);
    }

    public void displayAll() {
        System.out.println("\nBooking History:");
        for (Reservation r : reservationMap.values()) {
            System.out.println(r);
        }
    }
}

// Cancellation Service
class CancellationService {

    private InventoryService inventory;
    private BookingHistory history;

    // Stack to track released room IDs (LIFO)
    private Stack<String> rollbackStack;

    public CancellationService(InventoryService inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
        this.rollbackStack = new Stack<>();
    }

    public void cancelBooking(String reservationId) {
        System.out.println("\nAttempting cancellation for ID: " + reservationId);

        Reservation r = history.getReservation(reservationId);

        // Validation
        if (r == null) {
            System.out.println("❌ Cancellation Failed: Reservation does not exist.");
            return;
        }

        if (!r.isActive()) {
            System.out.println("❌ Cancellation Failed: Already cancelled.");
            return;
        }

        // Step 1: Push room ID to rollback stack
        rollbackStack.push(r.getRoomId());

        // Step 2: Restore inventory
        inventory.increment(r.getRoomType());

        // Step 3: Update reservation status
        r.cancel();

        System.out.println("✅ Cancellation Successful for " + reservationId);
        System.out.println("Released Room ID: " + r.getRoomId());
    }

    public void displayRollbackStack() {
        System.out.println("\nRollback Stack (Recent Releases): " + rollbackStack);
    }
}

// Main Class
public class UseCase10BookingCancellation {
    public static void main(String[] args) {

        // Setup
        InventoryService inventory = new InventoryService();
        BookingHistory history = new BookingHistory();

        // Simulated confirmed bookings
        Reservation r1 = new Reservation("R101", "Alice", "Deluxe", "DE1");
        Reservation r2 = new Reservation("R102", "Bob", "Standard", "ST1");

        history.addReservation(r1);
        history.addReservation(r2);

        // Inventory reduced due to booking
        inventory.decrement("Deluxe");
        inventory.decrement("Standard");

        // Cancellation Service
        CancellationService cancellationService =
                new CancellationService(inventory, history);

        // Perform cancellations
        cancellationService.cancelBooking("R101"); // valid
        cancellationService.cancelBooking("R101"); // already cancelled
        cancellationService.cancelBooking("R999"); // invalid ID

        // Display final state
        history.displayAll();
        inventory.displayInventory();
        cancellationService.displayRollbackStack();
    }
}
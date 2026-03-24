import java.io.*;
import java.util.*;

// Reservation class (Serializable)
class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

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

// Inventory Service (Serializable)
class InventoryService implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<String, Integer> inventory;

    public InventoryService() {
        inventory = new HashMap<>();
        inventory.put("Standard", 2);
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 1);
    }

    public Map<String, Integer> getInventory() {
        return inventory;
    }

    public void setInventory(Map<String, Integer> inventory) {
        this.inventory = inventory;
    }

    public void displayInventory() {
        System.out.println("\nInventory State:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// Booking History (Serializable)
class BookingHistory implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Reservation> reservations;

    public BookingHistory() {
        reservations = new ArrayList<>();
    }

    public void addReservation(Reservation r) {
        reservations.add(r);
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void displayHistory() {
        System.out.println("\nBooking History:");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }
}

// Wrapper class to persist complete system state
class SystemState implements Serializable {
    private static final long serialVersionUID = 1L;

    private BookingHistory bookingHistory;
    private InventoryService inventoryService;

    public SystemState(BookingHistory bookingHistory, InventoryService inventoryService) {
        this.bookingHistory = bookingHistory;
        this.inventoryService = inventoryService;
    }

    public BookingHistory getBookingHistory() {
        return bookingHistory;
    }

    public InventoryService getInventoryService() {
        return inventoryService;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    // Save state to file
    public static void save(SystemState state) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(state);
            System.out.println("✅ System state saved successfully.");

        } catch (IOException e) {
            System.out.println("❌ Error saving system state: " + e.getMessage());
        }
    }

    // Load state from file
    public static SystemState load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            SystemState state = (SystemState) ois.readObject();
            System.out.println("✅ System state loaded successfully.");
            return state;

        } catch (FileNotFoundException e) {
            System.out.println("⚠ No saved state found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ Error loading state. Starting with clean system.");
        }

        return null;
    }
}

// Main Class
public class UseCase12DataPersistenceRecovery {
    public static void main(String[] args) {

        // Attempt to load previous state
        SystemState state = PersistenceService.load();

        BookingHistory history;
        InventoryService inventory;

        if (state != null) {
            history = state.getBookingHistory();
            inventory = state.getInventoryService();
        } else {
            // Fresh start
            history = new BookingHistory();
            inventory = new InventoryService();

            // Simulate some bookings
            history.addReservation(new Reservation("R101", "Alice", "Deluxe"));
            history.addReservation(new Reservation("R102", "Bob", "Standard"));
        }

        // Display current state
        history.displayHistory();
        inventory.displayInventory();

        // Save state before shutdown
        PersistenceService.save(new SystemState(history, inventory));
    }
}
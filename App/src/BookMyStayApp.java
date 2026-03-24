import java.util.*;

// Reservation class (same as Use Case 5)
class Reservation {
    private String guestName;
    private String roomType;
    private int nights;

    public Reservation(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNights() {
        return nights;
    }

    @Override
    public String toString() {
        return "Reservation [Guest=" + guestName +
                ", RoomType=" + roomType +
                ", Nights=" + nights + "]";
    }
}

// Inventory Service
class InventoryService {
    private Map<String, Integer> roomInventory;

    public InventoryService() {
        roomInventory = new HashMap<>();
        roomInventory.put("Standard", 2);
        roomInventory.put("Deluxe", 2);
        roomInventory.put("Suite", 1);
    }

    public boolean isAvailable(String roomType) {
        return roomInventory.getOrDefault(roomType, 0) > 0;
    }

    public void decrement(String roomType) {
        roomInventory.put(roomType, roomInventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (Map.Entry<String, Integer> entry : roomInventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// Booking Service (Core Allocation Logic)
class BookingService {
    private Queue<Reservation> requestQueue;
    private InventoryService inventoryService;

    // Tracks all allocated room IDs globally
    private Set<String> allocatedRoomIds;

    // Maps roomType -> set of allocated room IDs
    private Map<String, Set<String>> roomAllocationMap;

    private int roomCounter = 1;

    public BookingService(Queue<Reservation> queue, InventoryService inventory) {
        this.requestQueue = queue;
        this.inventoryService = inventory;
        this.allocatedRoomIds = new HashSet<>();
        this.roomAllocationMap = new HashMap<>();
    }

    // Generate unique room ID
    private String generateRoomId(String roomType) {
        String roomId;
        do {
            roomId = roomType.substring(0, 2).toUpperCase() + roomCounter++;
        } while (allocatedRoomIds.contains(roomId));

        return roomId;
    }

    // Process booking requests FIFO
    public void processBookings() {
        while (!requestQueue.isEmpty()) {
            Reservation reservation = requestQueue.poll();

            System.out.println("\nProcessing: " + reservation);

            String roomType = reservation.getRoomType();

            // Check availability
            if (!inventoryService.isAvailable(roomType)) {
                System.out.println("❌ No rooms available for " + roomType);
                continue;
            }

            // Generate unique room ID
            String roomId = generateRoomId(roomType);

            // Atomic allocation logic
            allocatedRoomIds.add(roomId);

            roomAllocationMap
                    .computeIfAbsent(roomType, k -> new HashSet<>())
                    .add(roomId);

            inventoryService.decrement(roomType);

            System.out.println("✅ Booking Confirmed!");
            System.out.println("Guest: " + reservation.getGuestName());
            System.out.println("Allocated Room ID: " + roomId);
        }
    }

    public void displayAllocations() {
        System.out.println("\nRoom Allocations:");
        for (Map.Entry<String, Set<String>> entry : roomAllocationMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// Main Class
public class UseCase6RoomAllocationService {
    public static void main(String[] args) {

        // Step 1: Create Queue (from Use Case 5)
        Queue<Reservation> requestQueue = new LinkedList<>();

        requestQueue.offer(new Reservation("Alice", "Deluxe", 2));
        requestQueue.offer(new Reservation("Bob", "Standard", 1));
        requestQueue.offer(new Reservation("Charlie", "Suite", 3));
        requestQueue.offer(new Reservation("David", "Suite", 2)); // Should fail

        // Step 2: Initialize Inventory
        InventoryService inventory = new InventoryService();

        // Step 3: Booking Service
        BookingService bookingService = new BookingService(requestQueue, inventory);

        // Step 4: Process Bookings (FIFO)
        bookingService.processBookings();

        // Step 5: Display results
        bookingService.displayAllocations();
        inventory.displayInventory();
    }
}
// Version 3.1 - Refactored

import java.util.HashMap;
import java.util.Map;

// Room Inventory Class (Centralized Management)
class RoomInventory {

    // HashMap to store room type -> availability
    private Map<String, Integer> inventory;

    // Constructor (Initialize Inventory)
    public RoomInventory() {
        inventory = new HashMap<>();

        // Initial room availability
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    // Get availability of a specific room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability (controlled modification)
    public void updateAvailability(String roomType, int newCount) {
        if (inventory.containsKey(roomType)) {
            inventory.put(roomType, newCount);
        } else {
            System.out.println("Room type not found: " + roomType);
        }
    }

    // Display full inventory
    public void displayInventory() {
        System.out.println("=== Current Room Inventory ===");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

// Main Class
public class UseCase3InventorySetup {

    public static void main(String[] args) {

        // Initialize Inventory
        RoomInventory inventory = new RoomInventory();

        // Display Initial Inventory
        inventory.displayInventory();

        System.out.println("\n--- Checking Availability ---");
        System.out.println("Single Room Available: " + inventory.getAvailability("Single Room"));
        System.out.println("Double Room Available: " + inventory.getAvailability("Double Room"));

        // Update Inventory
        System.out.println("\n--- Updating Inventory ---");
        inventory.updateAvailability("Single Room", 4);
        inventory.updateAvailability("Suite Room", 1);

        // Display Updated Inventory
        System.out.println();
        inventory.displayInventory();
    }
}

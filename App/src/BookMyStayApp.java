import java.util.LinkedList;
import java.util.Queue;

// Reservation class representing a booking request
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

// Booking Request Queue Manager
class BookingRequestQueue {
    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    // Add booking request to queue
    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
        System.out.println("Request added: " + reservation);
    }

    // View next request (without removing)
    public Reservation peekRequest() {
        return requestQueue.peek();
    }

    // Process next request (FIFO)
    public Reservation processRequest() {
        return requestQueue.poll();
    }

    // Display all pending requests
    public void displayQueue() {
        if (requestQueue.isEmpty()) {
            System.out.println("No pending booking requests.");
            return;
        }

        System.out.println("\nCurrent Booking Request Queue:");
        for (Reservation r : requestQueue) {
            System.out.println(r);
        }
    }
}

// Main class
public class UseCase5BookingRequestQueue {
    public static void main(String[] args) {

        BookingRequestQueue queue = new BookingRequestQueue();

        // Simulating guest booking requests
        queue.addRequest(new Reservation("Alice", "Deluxe", 2));
        queue.addRequest(new Reservation("Bob", "Standard", 1));
        queue.addRequest(new Reservation("Charlie", "Suite", 3));

        // Display queue
        queue.displayQueue();

        // Peek next request
        System.out.println("\nNext request to process: " + queue.peekRequest());

        // Process requests (FIFO)
        System.out.println("\nProcessing request: " + queue.processRequest());

        // Display queue after processing
        queue.displayQueue();
    }
}

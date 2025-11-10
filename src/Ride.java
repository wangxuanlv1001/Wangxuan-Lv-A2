import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;

/**
 * Ride class for PROG2004 Assignment 2
 * Park Rides Visitor Management System (PRVMS)
 * Fully implements RideInterface and all requirements from Part 1 to Part 7
 */
public class Ride implements RideInterface {

    // Instance variables (Part 1 + Part 5)
    private String rideName;
    private int maxRider;                    // Max visitors per cycle
    private int numOfCycles;                 // How many cycles have run
    private Employee operator;               // Must have operator to run
    private Queue<Visitor> waitingQueue;     // FIFO waiting line (Part 3)
    private LinkedList<Visitor> rideHistory; // History of riders (Part 4A)

    // Constructors
    public Ride() {
        this.waitingQueue = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
        this.numOfCycles = 0;
    }

    public Ride(String rideName, int maxRider) {
        this();
        this.rideName = rideName;
        this.maxRider = maxRider;
    }

    // Getters and Setters
    public String getRideName() {
        return rideName;
    }

    public void setRideName(String rideName) {
        this.rideName = rideName;
    }

    public int getMaxRider() {
        return maxRider;
    }

    public void setMaxRider(int maxRider) {
        this.maxRider = maxRider;
    }

    public Employee getOperator() {
        return operator;
    }

    public void setOperator(Employee operator) {
        this.operator = operator;
        System.out.println(operator != null ?
                operator.getName() + " is now operating " + rideName :
                "No operator assigned to " + rideName);
    }

    public int getNumOfCycles() {
        return numOfCycles;
    }

    // ==================== Part 3: Queue Methods ====================
    @Override
    public void addVisitorToQueue(Visitor v) {
        if (v == null) {
            System.out.println("Error: Cannot add null visitor to queue.");
            return;
        }
        waitingQueue.offer(v);
        System.out.println(v.getName() + " has joined the queue for " + rideName);
    }

    @Override
    public void removeVisitorFromQueue() {
        Visitor v = waitingQueue.poll();
        if (v == null) {
            System.out.println("Queue is empty. No visitor to remove from " + rideName);
        } else {
            System.out.println(v.getName() + " has left the queue for " + rideName);
        }
    }

    @Override
    public void printQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Waiting queue for " + rideName + " is EMPTY.");
            return;
        }
        System.out.println("=== Waiting Queue for " + rideName + " (" + waitingQueue.size() + " visitors) ===");
        int position = 1;
        for (Visitor v : waitingQueue) {
            System.out.println(position++ + ". " + v.getName() + " (Ticket: " + v.getTicketId() + ")");
        }
        System.out.println();
    }

    // ==================== Part 4A: History Methods ====================
    @Override
    public void addVisitorToHistory(Visitor v) {
        if (v == null) {
            System.out.println("Error: Cannot add null visitor to history.");
            return;
        }
        if (!rideHistory.contains(v)) {
            rideHistory.add(v);
            System.out.println(v.getName() + " successfully rode " + rideName + " and added to history.");
        } else {
            System.out.println(v.getName() + " has already ridden " + rideName + " before.");
        }
    }

    @Override
    public boolean checkVisitorFromHistory(Visitor v) {
        if (v == null) {
            System.out.println("Error: Visitor is null.");
            return false;
        }
        boolean hasRidden = rideHistory.contains(v);
        System.out.println(v.getName() + (hasRidden ? " HAS" : " has NOT") + " ridden " + rideName + " before.");
        return hasRidden;
    }

    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.println(rideName + " has been ridden by " + count + " visitor(s) in total.");
        return count;
    }

    @Override
    public void printRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("No one has ridden " + rideName + " yet.");
            return;
        }
        System.out.println("=== Ride History for " + rideName + " (" + rideHistory.size() + " total) ===");
        Iterator<Visitor> it = rideHistory.iterator();
        int count = 1;
        while (it.hasNext()) {
            Visitor v = it.next();
            System.out.println(count++ + ". " + v.getName() + " (Age: " + v.getAge() + ", Ticket: " + v.getTicketId() + ")");
        }
        System.out.println();
    }

    // ==================== Part 4B: Sorting with Comparator ====================
    public void sortRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("History is empty, nothing to sort.");
            return;
        }
        rideHistory.sort(new VisitorComparator());
        System.out.println("Ride history for " + rideName + " has been sorted by name then age.");
    }

    // ==================== Part 5: Run One Cycle ====================
    @Override
    public void runOneCycle() {
        if (operator == null) {
            System.out.println("Cannot run " + rideName + ": No operator assigned!");
            return;
        }
        if (waitingQueue.isEmpty()) {
            System.out.println("Cannot run " + rideName + ": No visitors in queue!");
            return;
        }

        int ridersThisCycle = 0;
        System.out.println("\nStarting one cycle of " + rideName + " (max " + maxRider + " riders)...");

        while (ridersThisCycle < maxRider && !waitingQueue.isEmpty()) {
            Visitor v = waitingQueue.poll();
            rideHistory.add(v);
            System.out.println("   " + v.getName() + " is enjoying " + rideName + "!");
            ridersThisCycle++;
        }

        numOfCycles++;
        System.out.println("Cycle completed! " + ridersThisCycle + " visitor(s) rode. Total cycles: " + numOfCycles + "\n");
    }

    // ==================== Part 6: Export to File ====================
    public void exportRideHistory(String filename) {
        try (PrintWriter pw = new PrintWriter(filename)) {
            for (Visitor v : rideHistory) {
                // name,age,phone,ticketId,hasFastPass
                pw.println(v.toString());
            }
            System.out.println("Ride history successfully exported to " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Error writing file " + filename + ": " + e.getMessage());
        }
    }

    // ==================== Part 7: Import from File ====================
    public void importRideHistory(String filename) {
        rideHistory.clear();  // Start fresh or append as you prefer
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Import failed: File " + filename + " not found.");
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            int imported = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1].trim());
                    String phone = parts[2].trim();
                    String ticketId = parts[3].trim();
                    boolean hasFastPass = Boolean.parseBoolean(parts[4].trim());

                    Visitor v = new Visitor(name, age, phone, ticketId, hasFastPass);
                    rideHistory.add(v);
                    imported++;
                }
            }
            System.out.println("Successfully imported " + imported + " visitors from " + filename);
        } catch (Exception e) {
            System.out.println("Error reading file " + filename + ": " + e.getMessage());
        }
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "Ride{name='" + rideName + "', maxRider=" + maxRider +
                ", operator=" + (operator != null ? operator.getName() : "none") +
                ", queue=" + waitingQueue.size() + ", history=" + rideHistory.size() + "}";
    }
}
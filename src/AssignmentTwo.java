public class AssignmentTwo {

    public static void main(String[] args) {
        AssignmentTwo a2 = new AssignmentTwo();

        System.out.println("=== PROG2004 Assignment 2 - All Parts Demonstration ===\n");

        a2.partThree();
        a2.partFourA();
        a2.partFourB();
        a2.partFive();
        a2.partSix();
        a2.partSeven();

        System.out.println("\n=== All Parts Completed Successfully ===");
    }

    // ==================== Part 3: Queue ====================
    public void partThree() {
        System.out.println("PART 3 - Waiting Queue (Queue<Visitor>)");
        System.out.println("=".repeat(60));

        Ride rollerCoaster = new Ride("Thunderbolt RollerCoaster", 10);

        Visitor v1 = new Visitor("Alice", 28, "0411111111", "V1001", true);
        Visitor v2 = new Visitor("Bob", 32, "0422222222", "V1002", false);
        Visitor v3 = new Visitor("Charlie", 19, "0433333333", "V1003", true);
        Visitor v4 = new Visitor("Diana", 25, "0444444444", "V1004", false);
        Visitor v5 = new Visitor("Eve", 30, "0455555555", "V1005", true);
        Visitor v6 = new Visitor("Frank", 35, "0466666666", "V1006", false);

        rollerCoaster.addVisitorToQueue(v1);
        rollerCoaster.addVisitorToQueue(v2);
        rollerCoaster.addVisitorToQueue(v3);
        rollerCoaster.addVisitorToQueue(v4);
        rollerCoaster.addVisitorToQueue(v5);
        rollerCoaster.addVisitorToQueue(v6);

        rollerCoaster.printQueue();

        rollerCoaster.removeVisitorFromQueue();  // Alice leaves
        rollerCoaster.removeVisitorFromQueue();  // Bob leaves

        rollerCoaster.printQueue();
        System.out.println();
    }

    // ==================== Part 4A: Ride History ====================
    public void partFourA() {
        System.out.println("PART 4A - Ride History (LinkedList + Iterator)");
        System.out.println("=".repeat(60));

        Ride waterRide = new Ride("Log Flume", 8);

        Visitor[] riders = {
                new Visitor("Jack", 27, "0477777777", "V2001", true),
                new Visitor("Sharon", 29, "0488888888", "V2002", false),
                new Visitor("Ben", 22, "0499999999", "V2003", true),
                new Visitor("Leo", 31, "0400000000", "V2004", false),
                new Visitor("Jenny", 26, "0412345678", "V2005", true)
        };

        for (Visitor v : riders) {
            waterRide.addVisitorToHistory(v);
        }

        waterRide.checkVisitorFromHistory(riders[1]);  // Sharon
        waterRide.checkVisitorFromHistory(new Visitor("Tom", 30, "0499999999", "V9999", false));

        waterRide.numberOfVisitors();
        waterRide.printRideHistory();  // Must use Iterator inside Ride.java
        System.out.println();
    }

    // ==================== Part 4B: Sorting with Comparator ====================
    public void partFourB() {
        System.out.println("PART 4B - Sorting Ride History using Comparator");
        System.out.println("=".repeat(60));

        Ride ferrisWheel = new Ride("Giant Ferris Wheel", 16);

        ferrisWheel.addVisitorToHistory(new Visitor("Zoe", 18, "0400000001", "V3001", false));
        ferrisWheel.addVisitorToHistory(new Visitor("Adam", 35, "0400000002", "V3002", true));
        ferrisWheel.addVisitorToHistory(new Visitor("Adam", 25, "0400000003", "V3003", false));  // same name, younger
        ferrisWheel.addVisitorToHistory(new Visitor("Nina", 29, "0400000004", "V3004", true));

        System.out.println("Before sorting:");
        ferrisWheel.printRideHistory();

        ferrisWheel.sortRideHistory();  // Uses VisitorComparator

        System.out.println("After sorting by name then age:");
        ferrisWheel.printRideHistory();
        System.out.println();
    }

    // ==================== Part 5: Run One Cycle ====================
    public void partFive() {
        System.out.println("PART 5 - Run One Cycle (Queue → History)");
        System.out.println("=".repeat(60));

        Ride hyperCoaster = new Ride("DC Rivals HyperCoaster", 12);

        Employee operator = new Employee("Sarah Connor", 38, "0400112233", "EMP001", "Senior Operator");
        hyperCoaster.setOperator(operator);

        // Add 15 visitors to queue
        for (int i = 1; i <= 15; i++) {
            Visitor v = new Visitor("Rider" + i, 18 + (i % 20), "04000000" + i, "TKT" + (1000 + i), i % 3 == 0);
            hyperCoaster.addVisitorToQueue(v);
        }

        hyperCoaster.printQueue();

        hyperCoaster.runOneCycle();  // 12 people ride, 3 remain in queue

        System.out.println("After one cycle:");
        hyperCoaster.printQueue();
        hyperCoaster.printRideHistory();
        System.out.println();
    }

    // ==================== Part 6: Export to File ====================
    public void partSix() {
        System.out.println("PART 6 - Export Ride History to CSV File");
        System.out.println("=".repeat(60));

        Ride popularRide = new Ride("Justice League Battle", 10);
        popularRide.setOperator(new Employee("Mike", 40, "0455555555", "EMP002", "Operator"));

        String[] names = {"Tom", "Shelly", "David", "Jack", "Lee", "Anna"};
        for (int i = 0; i < names.length; i++) {
            Visitor v = new Visitor(names[i], 20 + i*3, "04123456" + i, "VIP" + (800 + i), true);
            popularRide.addVisitorToHistory(v);
        }

        popularRide.printRideHistory();
        popularRide.exportRideHistory("ride_history_export.csv");
        System.out.println("Exported to ride_history_export.csv (check project folder)\n");
    }

    // ==================== Part 7: Import from File ====================
    public void partSeven() {
        System.out.println("PART 7 - Import Ride History from CSV File");
        System.out.println("=".repeat(60));

        Ride importedRide = new Ride("Imported Ghost Train", 6);

        // This will read the file we exported in Part 6
        importedRide.importRideHistory("ride_history_export.csv");

        importedRide.printRideHistory();
        importedRide.numberOfVisitors();

        // Bonus: sort after import
        importedRide.sortRideHistory();
        importedRide.printRideHistory();
        System.out.println();
    }
}
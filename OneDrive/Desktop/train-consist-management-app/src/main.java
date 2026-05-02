import java.util.LinkedList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class main {

    // ==============================
    // COACH CLASS
    // ==============================
    static class Coach {
        String coachId;
        String type;
        int capacity;
        boolean isAvailable;

        Coach(String coachId, String type, int capacity) {
            this.coachId = coachId;
            this.type = type;
            this.capacity = capacity;
            this.isAvailable = true;
        }

        void displayInfo() {
            System.out.println("  [" + coachId + "] " +
                             type + " | " +
                             capacity + " seats | " +
                             "Available: " + (isAvailable ? "Yes" : "No"));
        }
    }

    // ==============================
    // TRAIN CONSIST CLASS
    // ==============================
    static class TrainConsist {
        String trainName;
        LinkedList<Coach> coaches;

        TrainConsist(String trainName) {
            this.trainName = trainName;
            this.coaches = new LinkedList<>();
        }

        void addCoachToEnd(Coach coach) {
            coaches.addLast(coach);
            coach.isAvailable = false;
            System.out.println("✅ Added " + coach.coachId +
                             " to END of " + trainName);
        }

        void addCoachToFront(Coach coach) {
            coaches.addFirst(coach);
            coach.isAvailable = false;
            System.out.println("✅ Added " + coach.coachId +
                             " to FRONT of " + trainName);
        }

        Coach removeCoach(String coachId) {
            for (Coach c : coaches) {
                if (c.coachId.equals(coachId)) {
                    coaches.remove(c);
                    c.isAvailable = true;
                    System.out.println("🗑️ Removed " + coachId +
                                     " from " + trainName);
                    return c;
                }
            }
            System.out.println("❌ Coach " + coachId + " not found in train!");
            return null;
        }

        void displayTrain() {
            System.out.println("\n🚂 Train: " + trainName);
            System.out.println("Total coaches: " + coaches.size());
            System.out.println("Total capacity: " + getTotalCapacity() + " seats");
            System.out.println("----------------------------");
            if (coaches.isEmpty()) {
                System.out.println("  No coaches in this train!");
            } else {
                int position = 1;
                for (Coach c : coaches) {
                    System.out.print("  Position " + position + ": ");
                    c.displayInfo();
                    position++;
                }
            }
            System.out.println("----------------------------\n");
        }

        int getTotalCapacity() {
            int total = 0;
            for (Coach c : coaches) {
                total += c.capacity;
            }
            return total;
        }
    }

    // ==============================
    // COACH POOL CLASS
    // ==============================
    static class CoachPool {
        ArrayList<Coach> availableCoaches;

        CoachPool() {
            this.availableCoaches = new ArrayList<>();
        }

        void addToPool(Coach coach) {
            availableCoaches.add(coach);
        }

        void removeFromPool(Coach coach) {
            availableCoaches.remove(coach);
        }

        void displayPool() {
            System.out.println("\n🏭 Coach Pool:");
            System.out.println("Available: " + availableCoaches.size() + " coaches");
            System.out.println("----------------------------");
            if (availableCoaches.isEmpty()) {
                System.out.println("  No coaches available in pool!");
            } else {
                for (Coach c : availableCoaches) {
                    c.displayInfo();
                }
            }
            System.out.println("----------------------------\n");
        }
    }

    // ==============================
    // COACH REGISTRY CLASS
    // ==============================
    static class CoachRegistry {
        HashMap<String, Coach> registry;

        CoachRegistry() {
            this.registry = new HashMap<>();
        }

        void register(Coach coach) {
            registry.put(coach.coachId, coach);
        }

        Coach findById(String coachId) {
            return registry.get(coachId);
        }

        void displayRegistry() {
            System.out.println("\n📋 All Registered Coaches:");
            System.out.println("Total: " + registry.size());
            System.out.println("----------------------------");
            for (String id : registry.keySet()) {
                registry.get(id).displayInfo();
            }
            System.out.println("----------------------------\n");
        }
    }

    // ==============================
    // DISPLAY MENU
    // ==============================
    static void displayMenu() {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║   TRAIN MANAGEMENT SYSTEM    ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Display Train             ║");
        System.out.println("║  2. Display Coach Pool        ║");
        System.out.println("║  3. Add Coach to Train (End)  ║");
        System.out.println("║  4. Add Coach to Train(Front) ║");
        System.out.println("║  5. Remove Coach from Train   ║");
        System.out.println("║  6. Find Coach by ID          ║");
        System.out.println("║  7. Display All Coaches       ║");
        System.out.println("║  8. Exit                      ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("Enter your choice: ");
    }

    // ==============================
    // MAIN METHOD
    // ==============================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize system
        CoachRegistry registry = new CoachRegistry();
        CoachPool pool = new CoachPool();
        TrainConsist train = new TrainConsist("Express-2026");

        // Create and register coaches
        Coach[] coaches = {
            new Coach("C001", "General", 90),
            new Coach("C002", "Sleeper", 72),
            new Coach("C003", "AC", 52),
            new Coach("C004", "Sleeper", 72),
            new Coach("C005", "General", 90),
            new Coach("C006", "AC", 52),
            new Coach("C007", "Sleeper", 72),
            new Coach("C008", "General", 90)
        };

        // Register all and add to pool
        for (Coach c : coaches) {
            registry.register(c);
            pool.addToPool(c);
        }

        System.out.println("🚂 Train Consist Management System");
        System.out.println("System initialized with 8 coaches!\n");

        // Menu loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    train.displayTrain();
                    break;

                case 2:
                    pool.displayPool();
                    break;

                case 3:
                    System.out.print("Enter Coach ID to add to end: ");
                    String addEndId = scanner.nextLine().toUpperCase();
                    Coach addEnd = registry.findById(addEndId);
                    if (addEnd == null) {
                        System.out.println("❌ Coach not found in registry!");
                    } else if (!addEnd.isAvailable) {
                        System.out.println("❌ Coach " + addEndId + " is already in a train!");
                    } else {
                        pool.removeFromPool(addEnd);
                        train.addCoachToEnd(addEnd);
                    }
                    break;

                case 4:
                    System.out.print("Enter Coach ID to add to front: ");
                    String addFrontId = scanner.nextLine().toUpperCase();
                    Coach addFront = registry.findById(addFrontId);
                    if (addFront == null) {
                        System.out.println("❌ Coach not found in registry!");
                    } else if (!addFront.isAvailable) {
                        System.out.println("❌ Coach " + addFrontId + " is already in a train!");
                    } else {
                        pool.removeFromPool(addFront);
                        train.addCoachToFront(addFront);
                    }
                    break;

                case 5:
                    System.out.print("Enter Coach ID to remove from train: ");
                    String removeId = scanner.nextLine().toUpperCase();
                    Coach removed = train.removeCoach(removeId);
                    if (removed != null) {
                        pool.addToPool(removed);
                        System.out.println("♻️ Coach returned to pool!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Coach ID to find: ");
                    String findId = scanner.nextLine().toUpperCase();
                    Coach found = registry.findById(findId);
                    if (found != null) {
                        System.out.println("\nCoach found:");
                        found.displayInfo();
                    } else {
                        System.out.println("❌ Coach " + findId + " not in registry!");
                    }
                    break;

                case 7:
                    registry.displayRegistry();
                    break;

                case 8:
                    System.out.println("\n👋 Exiting Train Management System!");
                    System.out.println("Thank you for using the system!");
                    running = false;
                    break;

                default:
                    System.out.println("❌ Invalid choice! Please enter 1-8");
            }
        }
        scanner.close();
    }
}
import java.util.Scanner;

public class Main {

    static Tracker tracker = new Tracker();
    static Scanner sc      = new Scanner(System.in);

    public static void main(String[] args) {
        banner();
        System.out.printf("  Loaded %d problems from storage.%n%n",
            tracker.getProblems().size());

        while (true) {
            printMenu();
            System.out.print("  → ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1"  -> addProblem();
                case "2"  -> tracker.listAll();
                case "3"  -> filterMenu();
                case "4"  -> searchProblem();
                case "5"  -> Statistics.show(tracker.getProblems());
                case "6"  -> markRevision();
                case "7"  -> deleteProblem();
                case "8"  -> tracker.exportCSV();                
                case "0"  -> { System.out.println("\n  Goodbye! Keep grinding. 💪\n"); return; }
                default   -> System.out.println("\n  Invalid choice. Try again.");
            }
        }
    }

    // ── Add problem flow ──────────────────────────────────────────────────────
    static void addProblem() {
        System.out.println("\n  ── ADD PROBLEM ──────────────────────────────");

        System.out.print("  Title       → ");
        String title = sc.nextLine().trim();
        if (title.isEmpty()) { System.out.println("  Title cannot be empty."); return; }

        System.out.println("  Topic       → [1] Array  [2] String  [3] LinkedList");
        System.out.println("                [4] Tree   [5] Graph   [6] DP");
        System.out.println("                [7] Sorting [8] Searching [9] Other");
        System.out.print("                → ");
        String topicChoice = sc.nextLine().trim();
        String topic = switch (topicChoice) {
            case "1" -> "Array";
            case "2" -> "String";
            case "3" -> "LinkedList";
            case "4" -> "Tree";
            case "5" -> "Graph";
            case "6" -> "DP";
            case "7" -> "Sorting";
            case "8" -> "Searching";
            default  -> "Other";
        };

        System.out.print("  Difficulty  → [1] Easy  [2] Medium  [3] Hard → ");
        String diffChoice = sc.nextLine().trim();
        String difficulty = switch (diffChoice) {
            case "1" -> "Easy";
            case "3" -> "Hard";
            default  -> "Medium";
        };

        System.out.print("  Platform    → [1] LeetCode  [2] HackerRank  [3] GFG  [4] Other → ");
        String platChoice = sc.nextLine().trim();
        String platform = switch (platChoice) {
            case "1" -> "LeetCode";
            case "2" -> "HackerRank";
            case "3" -> "GFG";
            default  -> "Other";
        };

        System.out.print("  Time taken  → (minutes) → ");
        int timeTaken = 0;
        try { timeTaken = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { timeTaken = 0; }

        System.out.print("  Notes/Hint  → (press Enter to skip) → ");
        String notes = sc.nextLine().trim();

        tracker.addProblem(title, topic, difficulty, platform, timeTaken, notes);
    }

    // ── Filter menu ───────────────────────────────────────────────────────────
    static void filterMenu() {
        System.out.println("\n  Filter by:");
        System.out.println("  [1] Topic");
        System.out.println("  [2] Difficulty");
        System.out.println("  [3] Platform");
        System.out.println("  [4] Needs Revision");
        System.out.print("\n  → ");
        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1" -> {
                System.out.print("  Topic → ");
                tracker.filterByTopic(sc.nextLine().trim());
            }
            case "2" -> {
                System.out.print("  Difficulty (Easy/Medium/Hard) → ");
                tracker.filterByDifficulty(sc.nextLine().trim());
            }
            case "3" -> {
                System.out.print("  Platform → ");
                tracker.filterByPlatform(sc.nextLine().trim());
            }
            case "4" -> tracker.showRevisions();
            default  -> System.out.println("  Invalid choice.");
        }
    }

    // ── Search ────────────────────────────────────────────────────────────────
    static void searchProblem() {
        System.out.print("\n  Search keyword → ");
        tracker.search(sc.nextLine().trim());
    }

    // ── Mark revision ─────────────────────────────────────────────────────────
    static void markRevision() {
        System.out.print("\n  Enter problem ID to toggle revision → ");
        try {
            tracker.markRevision(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            System.out.println("  Invalid ID.");
        }
    }

    // ── Delete ────────────────────────────────────────────────────────────────
    static void deleteProblem() {
        System.out.print("\n  Enter problem ID to delete → ");
        try {
            tracker.deleteProblem(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            System.out.println("  Invalid ID.");
        }
    }

    // ── Menu ──────────────────────────────────────────────────────────────────
    static void printMenu() {
        System.out.println("\n  " + "─".repeat(40));
        System.out.println("  [1] Add Problem");
        System.out.println("  [2] List All Problems");
        System.out.println("  [3] Filter Problems");
        System.out.println("  [4] Search Problems");
        System.out.println("  [5] Statistics Dashboard");
        System.out.println("  [6] Toggle Revision Flag");
        System.out.println("  [7] Delete Problem");
        System.out.println("  [8] Export to CSV");
        System.out.println("  [0] Exit");
        System.out.println("  " + "─".repeat(40));
    }

    // ── Banner ────────────────────────────────────────────────────────────────
    static void banner() {
        System.out.println("""
        
          ╔══════════════════════════════════════════════╗
          ║          DSA PROBLEM TRACKER v1.0            ║
          ║          Built by Murari Amara               ║
          ║          github.com/Murari911                ║
          ╚══════════════════════════════════════════════╝
        """);
    }
}

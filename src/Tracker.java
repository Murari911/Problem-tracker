import java.util.*;
import java.util.stream.*;

public class Tracker {

    private List<Problem> problems;
    private int nextId;

    // ── Constructor ───────────────────────────────────────────────────────────
    public Tracker() {
        this.problems = FileManager.load();
        this.nextId   = problems.isEmpty() ? 1 :
                        problems.stream().mapToInt(Problem::getId).max().getAsInt() + 1;
    }

    // ── Add a problem ─────────────────────────────────────────────────────────
    public void addProblem(String title, String topic, String difficulty,
                           String platform, int timeTaken, String notes) {
        String date = java.time.LocalDate.now().toString();
        Problem p   = new Problem(nextId++, title, topic, difficulty,
                                  platform, timeTaken, notes, date);
        problems.add(p);
        FileManager.save(problems);
        System.out.println("\n  ✅ Problem added — #" + p.getId() + " " + title);
    }

    // ── List all problems ─────────────────────────────────────────────────────
    public void listAll() {
        if (problems.isEmpty()) {
            System.out.println("\n  No problems logged yet. Start solving!");
            return;
        }
        printHeader();
        problems.forEach(System.out::println);
    }

    // ── Filter problems ───────────────────────────────────────────────────────
    public void filterByTopic(String topic) {
        List<Problem> filtered = problems.stream()
            .filter(p -> p.getTopic().equalsIgnoreCase(topic))
            .collect(Collectors.toList());
        printFiltered(filtered, "Topic: " + topic);
    }

    public void filterByDifficulty(String difficulty) {
        List<Problem> filtered = problems.stream()
            .filter(p -> p.getDifficulty().equalsIgnoreCase(difficulty))
            .collect(Collectors.toList());
        printFiltered(filtered, "Difficulty: " + difficulty);
    }

    public void filterByPlatform(String platform) {
        List<Problem> filtered = problems.stream()
            .filter(p -> p.getPlatform().equalsIgnoreCase(platform))
            .collect(Collectors.toList());
        printFiltered(filtered, "Platform: " + platform);
    }

    public void showRevisions() {
        List<Problem> filtered = problems.stream()
            .filter(Problem::needsRevision)
            .collect(Collectors.toList());
        printFiltered(filtered, "Needs Revision");
    }

    // ── Search by title ───────────────────────────────────────────────────────
    public void search(String keyword) {
        List<Problem> filtered = problems.stream()
            .filter(p -> p.getTitle().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
        printFiltered(filtered, "Search: " + keyword);
    }

    // ── Mark for revision ─────────────────────────────────────────────────────
    public void markRevision(int id) {
        problems.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .ifPresentOrElse(p -> {
                p.setNeedsRevision(!p.needsRevision());
                FileManager.save(problems);
                String status = p.needsRevision() ? "marked for revision" : "removed from revision";
                System.out.println("\n  ✅ Problem #" + id + " " + status);
            }, () -> System.out.println("\n  [ERROR] Problem #" + id + " not found"));
    }

    // ── Delete a problem ──────────────────────────────────────────────────────
    public void deleteProblem(int id) {
        boolean removed = problems.removeIf(p -> p.getId() == id);
        if (removed) {
            FileManager.save(problems);
            System.out.println("\n  ✅ Problem #" + id + " deleted");
        } else {
            System.out.println("\n  [ERROR] Problem #" + id + " not found");
        }
    }

    // ── Export CSV ────────────────────────────────────────────────────────────
    public void exportCSV() {
        FileManager.exportCSV(problems);
    }

    // ── Getters for statistics ────────────────────────────────────────────────
    public List<Problem> getProblems() { return problems; }

    // ── Print helpers ─────────────────────────────────────────────────────────
    private void printHeader() {
        System.out.println("\n  " + "─".repeat(90));
        System.out.printf("  %-6s %-35s %-12s %-8s %-12s %-6s %s%n",
            "ID", "TITLE", "TOPIC", "DIFF", "PLATFORM", "TIME", "DATE");
        System.out.println("  " + "─".repeat(90));
    }

    private void printFiltered(List<Problem> list, String label) {
        System.out.println("\n  Filter — " + label + " (" + list.size() + " results)");
        if (list.isEmpty()) {
            System.out.println("  No problems found.");
            return;
        }
        printHeader();
        list.forEach(System.out::println);
    }
}

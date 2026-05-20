import java.util.*;
import java.util.stream.*;

public class Statistics {

    // ── Show full dashboard ───────────────────────────────────────────────────
    public static void show(List<Problem> problems) {
        if (problems.isEmpty()) {
            System.out.println("\n  No data yet — start solving problems!");
            return;
        }

        System.out.println("\n  " + "═".repeat(52));
        System.out.println("         📊  DSA PROGRESS DASHBOARD");
        System.out.println("  " + "═".repeat(52));

        // ── Overall ──────────────────────────────────────────────────────────
        int total    = problems.size();
        long revise  = problems.stream().filter(Problem::needsRevision).count();
        int avgTime  = (int) problems.stream().mapToInt(Problem::getTimeTaken).average().orElse(0);

        System.out.printf("%n  %-25s %d%n",   "Total Solved:",    total);
        System.out.printf("  %-25s %d%n",     "Needs Revision:",  revise);
        System.out.printf("  %-25s %d min%n", "Avg Time/Problem:", avgTime);

        // ── By Difficulty ────────────────────────────────────────────────────
        System.out.println("\n  " + "─".repeat(52));
        System.out.println("  BY DIFFICULTY");
        System.out.println("  " + "─".repeat(52));

        Map<String, Long> byDiff = problems.stream()
            .collect(Collectors.groupingBy(Problem::getDifficulty, Collectors.counting()));

        long easy   = byDiff.getOrDefault("Easy",   0L);
        long medium = byDiff.getOrDefault("Medium", 0L);
        long hard   = byDiff.getOrDefault("Hard",   0L);

        System.out.printf("  %-10s %d  %s%n", "Easy",   easy,   bar(easy,   total));
        System.out.printf("  %-10s %d  %s%n", "Medium", medium, bar(medium, total));
        System.out.printf("  %-10s %d  %s%n", "Hard",   hard,   bar(hard,   total));

        // ── By Topic ─────────────────────────────────────────────────────────
        System.out.println("\n  " + "─".repeat(52));
        System.out.println("  BY TOPIC");
        System.out.println("  " + "─".repeat(52));

        Map<String, Long> byTopic = problems.stream()
            .collect(Collectors.groupingBy(Problem::getTopic, Collectors.counting()));

        byTopic.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .forEach(e -> System.out.printf("  %-18s %d  %s%n",
                e.getKey(), e.getValue(), bar(e.getValue(), total)));

        // ── By Platform ──────────────────────────────────────────────────────
        System.out.println("\n  " + "─".repeat(52));
        System.out.println("  BY PLATFORM");
        System.out.println("  " + "─".repeat(52));

        Map<String, Long> byPlat = problems.stream()
            .collect(Collectors.groupingBy(Problem::getPlatform, Collectors.counting()));

        byPlat.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .forEach(e -> System.out.printf("  %-18s %d%n", e.getKey(), e.getValue()));

        // ── Weak Topics (less than 3 problems) ───────────────────────────────
        System.out.println("\n  " + "─".repeat(52));
        System.out.println("  ⚠️  WEAK TOPICS (< 3 problems solved)");
        System.out.println("  " + "─".repeat(52));

        List<String> weak = byTopic.entrySet().stream()
            .filter(e -> e.getValue() < 3)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());

        if (weak.isEmpty()) System.out.println("  None — great coverage!");
        else weak.forEach(t -> System.out.println("  → " + t));

        // ── Slowest problems ──────────────────────────────────────────────────
        System.out.println("\n  " + "─".repeat(52));
        System.out.println("  🐢 SLOWEST PROBLEMS (top 3)");
        System.out.println("  " + "─".repeat(52));

        problems.stream()
            .sorted(Comparator.comparingInt(Problem::getTimeTaken).reversed())
            .limit(3)
            .forEach(p -> System.out.printf("  %-35s %d min%n", p.getTitle(), p.getTimeTaken()));

        System.out.println("\n  " + "═".repeat(52) + "\n");
    }

    // ── ASCII progress bar ────────────────────────────────────────────────────
    private static String bar(long count, int total) {
        int filled = total > 0 ? (int) ((count * 20) / total) : 0;
        return "█".repeat(filled) + "░".repeat(20 - filled);
    }
}

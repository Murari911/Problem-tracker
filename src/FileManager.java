import java.io.*;
import java.util.*;

public class FileManager {

    private static final String DATA_FILE = "problems.json";
    private static final String CSV_FILE  = "dsa_progress.csv";

    // ── Save all problems to JSON ─────────────────────────────────────────────
    public static void save(List<Problem> problems) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DATA_FILE))) {
            pw.println("[");
            for (int i = 0; i < problems.size(); i++) {
                String comma = (i < problems.size() - 1) ? "," : "";
                pw.println("  " + problems.get(i).toJson() + comma);
            }
            pw.println("]");
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not save data: " + e.getMessage());
        }
    }

    // ── Load problems from JSON ───────────────────────────────────────────────
    public static List<Problem> load() {
        List<Problem> problems = new ArrayList<>();
        File file = new File(DATA_FILE);
        if (!file.exists()) return problems;

        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line.trim());

            String content = sb.toString().trim();
            if (content.equals("[]") || content.isEmpty()) return problems;

            // Remove outer brackets
            content = content.substring(1, content.length() - 1).trim();

            // Split by },{ to get individual JSON objects
            String[] entries = content.split("\\},\\s*\\{");

            for (String entry : entries) {
                entry = entry.replace("{", "").replace("}", "").trim();
                Problem p = parseEntry(entry);
                if (p != null) problems.add(p);
            }

        } catch (IOException e) {
            System.out.println("  [ERROR] Could not load data: " + e.getMessage());
        }

        return problems;
    }

    // ── Parse one JSON entry into a Problem object ────────────────────────────
    private static Problem parseEntry(String entry) {
        try {
            Map<String, String> map = new HashMap<>();
            String[] pairs = entry.split(",(?=\")"); // split on comma before quote

            for (String pair : pairs) {
                String[] kv = pair.split(":", 2);
                if (kv.length < 2) continue;
                String key = kv[0].trim().replace("\"", "");
                String val = kv[1].trim().replace("\"", "");
                map.put(key, val);
            }

            Problem p = new Problem(
                Integer.parseInt(map.getOrDefault("id", "0")),
                map.getOrDefault("title", ""),
                map.getOrDefault("topic", ""),
                map.getOrDefault("difficulty", "Medium"),
                map.getOrDefault("platform", "LeetCode"),
                Integer.parseInt(map.getOrDefault("timeTaken", "0")),
                map.getOrDefault("notes", ""),
                map.getOrDefault("dateSolved", "")
            );
            if (map.getOrDefault("needsRevision", "false").equals("true")) {
                p.setNeedsRevision(true);
            }
            return p;

        } catch (Exception e) {
            return null;
        }
    }

    // ── Export to CSV ─────────────────────────────────────────────────────────
    public static void exportCSV(List<Problem> problems) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            pw.println("ID,Title,Topic,Difficulty,Platform,TimeTaken(min),DateSolved,NeedsRevision,Notes");
            for (Problem p : problems) {
                pw.printf("%d,\"%s\",%s,%s,%s,%d,%s,%b,\"%s\"%n",
                    p.getId(), p.getTitle(), p.getTopic(), p.getDifficulty(),
                    p.getPlatform(), p.getTimeTaken(), p.getDateSolved(),
                    p.needsRevision(), p.getNotes()
                );
            }
            System.out.println("\n  ✅ Exported to " + CSV_FILE);
        } catch (IOException e) {
            System.out.println("  [ERROR] Export failed: " + e.getMessage());
        }
    }
}

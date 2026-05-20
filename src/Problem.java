public class Problem {
    private int id;
    private String title;
    private String topic;
    private String difficulty; // Easy, Medium, Hard
    private String platform;   // LeetCode, HackerRank, GFG, Custom
    private int timeTaken;     // minutes
    private String notes;
    private boolean solved;
    private boolean needsRevision;
    private String dateSolved;

    // ── Constructor ───────────────────────────────────────────────────────────
    public Problem(int id, String title, String topic, String difficulty,
                   String platform, int timeTaken, String notes, String dateSolved) {
        this.id            = id;
        this.title         = title;
        this.topic         = topic;
        this.difficulty    = difficulty;
        this.platform      = platform;
        this.timeTaken     = timeTaken;
        this.notes         = notes;
        this.solved        = true;
        this.needsRevision = false;
        this.dateSolved    = dateSolved;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getId()            { return id; }
    public String getTitle()         { return title; }
    public String getTopic()         { return topic; }
    public String getDifficulty()    { return difficulty; }
    public String getPlatform()      { return platform; }
    public int    getTimeTaken()     { return timeTaken; }
    public String getNotes()         { return notes; }
    public boolean isSolved()        { return solved; }
    public boolean needsRevision()   { return needsRevision; }
    public String getDateSolved()    { return dateSolved; }

    // ── Setters ───────────────────────────────────────────────────────────────
    public void setNeedsRevision(boolean val) { this.needsRevision = val; }
    public void setNotes(String notes)        { this.notes = notes; }

    // ── To JSON string (manual — no external library) ─────────────────────────
    public String toJson() {
        return String.format(
            "{\"id\":%d,\"title\":\"%s\",\"topic\":\"%s\",\"difficulty\":\"%s\"," +
            "\"platform\":\"%s\",\"timeTaken\":%d,\"notes\":\"%s\"," +
            "\"solved\":%b,\"needsRevision\":%b,\"dateSolved\":\"%s\"}",
            id, escape(title), escape(topic), difficulty,
            platform, timeTaken, escape(notes),
            solved, needsRevision, dateSolved
        );
    }

    // ── Escape special chars for JSON ─────────────────────────────────────────
    private String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }

    // ── Display in terminal ───────────────────────────────────────────────────
    @Override
    public String toString() {
        String revFlag = needsRevision ? " [REVISE]" : "";
        return String.format(
            "  #%-4d %-35s %-12s %-8s %-12s %3dm  %s%s",
            id, title, topic, difficulty, platform, timeTaken, dateSolved, revFlag
        );
    }
}

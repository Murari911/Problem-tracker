# 📚 DSA Problem Tracker

A command-line Java application to track, analyse, and practice Data Structures & Algorithms problems. Built with core Java — no external libraries, no frameworks.

> Built by **Murari Amara** — B.Tech Cyber Security, VIT-AP  
> 🔗 [GitHub](https://github.com/Murari911) · [LeetCode](https://leetcode.com/u/Murari0313)

---

## 🎯 Features

- ✅ Log solved problems with topic, difficulty, platform, time taken, notes
- ✅ Filter by topic / difficulty / platform
- ✅ Search problems by keyword
- ✅ Mark problems for revision
- ✅ Statistics dashboard — weak topics, slowest problems, progress bars
- ✅ Export progress to CSV
- ✅ **Practice Test Mode** — timed sessions with clipboard disabled (no copy-paste)
- ✅ Data persisted to JSON file — no database needed
- ✅ Revision problems shown first in practice mode

---

## 📁 Project Structure

```
dsa-tracker/
└── src/
    ├── Main.java          # Entry point and CLI menu
    ├── Problem.java       # Data model — represents one problem
    ├── Tracker.java       # Core logic — add, filter, search, delete
    ├── FileManager.java   # JSON read/write and CSV export
    ├── Statistics.java    # Progress dashboard with ASCII charts
    └── PracticeTest.java  # Timed practice mode with clipboard guard
```

---

## ⚡ How to Run

**Requirements: Java JDK 17+**

```bash
git clone https://github.com/Murari911/dsa-tracker.git
cd dsa-tracker/src
javac *.java
java Main
```

---

## 🖥️ Menu

```
  ────────────────────────────────────────
  [1] Add Problem
  [2] List All Problems
  [3] Filter Problems
  [4] Search Problems
  [5] Statistics Dashboard
  [6] Toggle Revision Flag
  [7] Delete Problem
  [8] Export to CSV
  [9] 🎯 Practice Test Mode
  [0] Exit
  ────────────────────────────────────────
```

---

## 🎯 Practice Test Mode

The highlight feature — simulates real placement test conditions:

- **Clipboard disabled** — copy-paste is blocked for the entire session
- **30-minute timer** — auto-ends when time runs out
- **Revision problems appear first** — prioritizes weak areas
- **Session summary** — shows attempted, completed, skipped, time taken
- Clipboard automatically re-enabled after session ends

```
  ⛔ Clipboard DISABLED — copy-paste will not work
  Type 'done' when finished, 'skip' to skip, 'quit' to exit

  ────────────────────────────────────────────────────
  Problem #3 | Medium | Tree | LeetCode | ⏱ 24 min remaining
  Binary Tree Level Order Traversal
  ────────────────────────────────────────────────────
  Solve this problem in your IDE, then type your result:
  → done
  ✅ Marked complete!
  How long did it take? (minutes) → 18
```

---

## 📊 Statistics Dashboard

```
  ════════════════════════════════════════════════════
         📊  DSA PROGRESS DASHBOARD
  ════════════════════════════════════════════════════

  Total Solved:             42
  Needs Revision:           7
  Avg Time/Problem:         24 min

  ────────────────────────────────────────────────────
  BY DIFFICULTY
  ────────────────────────────────────────────────────
  Easy       18  ████████░░░░░░░░░░░░
  Medium     19  █████████░░░░░░░░░░░
  Hard        5  ██░░░░░░░░░░░░░░░░░░

  ────────────────────────────────────────────────────
  ⚠️  WEAK TOPICS (< 3 problems solved)
  ────────────────────────────────────────────────────
  → Graph
  → DP
```

---

## 🛠️ Concepts Covered

| Concept | Where Used |
|---|---|
| OOP — Classes & Objects | Problem.java |
| Encapsulation | Private fields + getters/setters |
| Collections Framework | ArrayList, HashMap, Stream API |
| File I/O | FileManager.java — JSON read/write |
| Multi-threading | PracticeTest.java — clipboard guard thread |
| Exception Handling | Throughout — try/catch |
| Lambda Expressions | Stream filters and collectors |
| Switch Expressions | Java 14+ switch in Main.java |
| JSON Parsing | Manual parsing — no external library |
| CSV Export | FileManager.exportCSV() |

---

## 📄 Data Storage

Problems are saved to `problems.json` in the project directory:

```json
[
  {
    "id": 1,
    "title": "Binary Tree Level Order Traversal",
    "topic": "Tree",
    "difficulty": "Medium",
    "platform": "LeetCode",
    "timeTaken": 22,
    "notes": "Use BFS with queue",
    "solved": true,
    "needsRevision": false,
    "dateSolved": "2025-10-14"
  }
]
```

---

## 🔐 Related Projects

👉 [Secure To-Do App — XSS Demo](https://github.com/Murari911/secure-todo-app)  
👉 [Network Port Scanner](https://github.com/Murari911/port-scanner)

---

## 👤 Author

**Murari Amara**  
B.Tech Cyber Security — VIT-AP, Amaravati  
📧 amaramurari7@gmail.com  
🔗 [GitHub](https://github.com/Murari911) · [LeetCode](https://leetcode.com/u/Murari0313)

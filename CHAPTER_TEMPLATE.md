# 📐 Chapter Template

The layout every chapter in this repository follows. Keep it consistent so the whole repo reads like one book.

---

## 📂 Folder Layout

```text
NN-short-name/
├── N.1-notes/
│   └── README.md
├── N.2-assignment/
│   └── README.md
├── N.3-mini-project/            ← only if the lesson has enough practical code
│   ├── README.md
│   └── ProjectName.java
└── N.4-leetcode/                ← only if problems genuinely fit
    ├── README.md                ← index of the chapter's problems
    └── <number>-<slug>/
        ├── README.md
        └── Solution.java
```

* Folder names: lowercase, hyphenated, and `intro` (never `introduction`).
* Never commit `.class` files (the `.gitignore` already blocks them).

---

## 📚 N.1 Notes

* `# <emoji> Title` — one `#` heading per file.
* Numbered sections as `## 1. <emoji> Section Title`; subsections as `###`, then `####`.
* Explain the idea first, then show the Java.
* Include a **Common Mistakes** section when the topic has typical traps.
* End with `## 🔑 Key Takeaways`.
* Use **visuals** where a picture beats a paragraph:
  * Mermaid (` ```mermaid `) for flowcharts and call sequences.
  * ` ```text ` diagrams for memory pictures, traces, and execution order.
  * No image files. Every diagram lives in the markdown, so it stays editable and consistent.
* Footer: a divider, then Previous / Home / Next links.

---

## 📝 N.2 Assignment

```text
# 📝 <Topic> — Assignment
## 📌 Instructions
## Q1. <emoji> Title
   ...question...
   <details> ...solution... </details>
## Q2. ...
## 💭 Reflection
```

* Every question has a hidden solution (`<details>`) so the learner can self-check.
* Mix concept questions, tracing/prediction, debugging, and small programs.

---

## 🛠️ N.3 Mini-Project

```text
# 🛠️ Mini Project — Name
## 🎯 Goal
## ✨ Features
## 🧠 Concepts Practiced     ← table: Concept | Application | Chapter
## ▶️ How to Run
## 🧪 Example Session
## 📝 Design Notes
## 🚀 Possible Extensions
```

**Rules**

1. Use only concepts from **this chapter and earlier ones**.
2. If something new is unavoidable, mark it `✨ New in this project` in the table and explain it under Design Notes.
3. The Java file must compile and run exactly as the README shows.

---

## 🧩 N.4 LeetCode

* Priority: **Top Interview 150**. If none fit, other popular or important problems.
* Add a problem only when the learner already knows everything it needs. Never force one into a chapter.
* Each problem folder has a `README.md` and a tested `Solution.java`.

Problem `README.md` sections:

```text
# 🧩 LeetCode #N — Title          (link · difficulty · tag)
## 🎯 Goal
## 📋 Problem                     (examples + constraints)
## 🧠 Concepts Practiced
## 🔑 Key Technique               (when there is one)
## 💡 Hints                       (progressive — never the answer)
## ⚠️ Important Detail
## 📊 Complexity
## 🎯 Learning Objective
```

The chapter's `README.md` index lists the problems in a table with a suggested order.

---

## ✅ Definition of Done

- [ ] Notes, assignment (with solutions), and any mini-project/LeetCode folders follow the layouts above
- [ ] All Java code was compiled and run
- [ ] Mermaid diagrams render on GitHub
- [ ] Relative links work (Previous / Next, images)
- [ ] The progress table in the root `README.md` is updated

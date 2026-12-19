# 🧠 Introduction to DSA, Time & Space Complexity

## 1. 🤔 What is DSA?

**DSA** stands for **Data Structures and Algorithms**.

It combines two closely related ideas:

* **Data Structures** → how data is organized and stored
* **Algorithms** → how problems are solved using a sequence of steps

```mermaid
flowchart TD
    DSA["DSA"] --> DS["Data Structures<br/>Organize data"]
    DSA --> AL["Algorithms<br/>Solve problems"]
```

---

## 2. 🗂️ Data Structures

A **data structure** is a systematic way of organizing and storing data so that it can be accessed and modified effectively.

Common examples include:

* Arrays
* Linked Lists
* Stacks
* Queues
* Trees
* Graphs

Different data structures are useful for different kinds of problems.

For example:

* A **stack** is useful when the most recently added item should be handled first.
* A **queue** is useful when items should be handled in the order they arrive.
* A **tree** is useful for hierarchical information.
* A **graph** is useful for networks and relationships.

The important idea is:

> **How data is organized affects how efficiently we can work with it.**

---

## 3. ⚙️ Algorithms

An **algorithm** is a finite sequence of well-defined and unambiguous steps used to solve a problem or perform a task.

An algorithm generally:

1. Receives input
2. Processes that input through a sequence of steps
3. Produces an output

An algorithm is a **logical plan**, not a programming language.

The same algorithm can later be implemented using Java, C++, Python, or another language.

### Example — Finding the Largest of Three Numbers

Suppose we have three numbers.

The general algorithm is:

```text
Input three numbers
        ↓
Compare the numbers
        ↓
Determine which is largest
        ↓
Output the largest number
```

Notice that there is no Java, C++, or Python here.

We are describing the **logic of the solution**.

---

## 4. ✅ Characteristics of a Good Algorithm

A good algorithm should have several important characteristics.

### 1. Finite

The algorithm must eventually terminate.

It cannot continue executing forever.

### 2. Definite / Unambiguous

Every step should be clearly defined.

There should not be multiple confusing interpretations of the same instruction.

### 3. Effective

Each step should be practical and executable.

### 4. Well-Specified Input and Output

The algorithm should clearly define:

* What information it receives
* What result it produces

### 5. Language-Independent

The algorithm should describe the solution logically rather than depend on a specific programming language.

### 6. Efficient

The algorithm should avoid unnecessary use of:

* Time
* Memory

### 7. Understandable

The logic should be simple enough to read, verify, explain, and maintain.

---

## 5. 🎯 Why DSA Matters

Two algorithms can solve the same problem while requiring very different amounts of work.

For small inputs, the difference may not be noticeable.

For very large inputs, it can become significant.

### Scalability

Consider two solutions to the same problem:

```text
Small input
     ↓
Both solutions seem fast
     ↓
Input becomes much larger
     ↓
One solution scales well
     ↓
The other becomes increasingly expensive
```

This is why we study how algorithms behave as the input grows.

### DSA Helps With

* Searching
* Sorting
* Databases
* Memory management
* Routing
* Scheduling
* File systems
* Networks
* Social relationships

DSA is therefore not simply about memorizing data structures.

It is about **choosing appropriate ways to organize data and solve problems efficiently**.

---

## 6. 🌳 Classification of Data Structures

Data structures can broadly be classified as:

* **Linear**
* **Non-linear**

```mermaid
flowchart TD
    D["DATA STRUCTURES"] --> L["LINEAR STRUCTURES"]
    D --> N["NON-LINEAR STRUCTURES"]
    L --> A["ARRAYS"]
    L --> S["STACKS"]
    L --> Q["QUEUES"]
    L --> LL["LINKED LISTS"]
    N --> T["TREES"]
    N --> G["GRAPHS"]
```


### Linear Data Structures

In a **linear data structure**, elements are arranged in a sequence.

Common examples:

#### Arrays

Elements are organized using positions or indexes.

#### Linked Lists

Elements are stored in nodes connected through links/references.

#### Stacks

Follow:

```text
LIFO
Last In, First Out
```

The most recently added element is handled first.

#### Queues

Follow:

```text
FIFO
First In, First Out
```

The earliest added element is handled first.

---

### Non-Linear Data Structures

In a **non-linear data structure**, elements are not arranged as one simple sequence.

They may form:

* Hierarchies
* Networks
* Multiple relationships

#### Trees

A tree represents hierarchical relationships.

```mermaid
flowchart TD
    R["Root"] --> N1["Node"]
    R --> N2["Node"]
    N1 --> N3["Node"]
    N1 --> N4["Node"]
```

Examples include:

* Binary Trees
* Binary Search Trees
* Heaps

Applications include:

* File systems
* Organizational hierarchies
* Searching
* Priority-based processing

#### Graphs

A graph consists of **vertices (nodes)** connected by **edges**.

```mermaid
flowchart LR
    A(("A")) --- B(("B"))
    A --- C(("C"))
    B --- D(("D"))
    C --- D
```

Graphs can represent:

* Road networks
* Computer networks
* Social relationships
* Connections between systems

---

## 7. 🔬 Algorithm Analysis

**Algorithm analysis** studies how an algorithm's resource requirements change as the input size increases.

The two main resources we analyze are:

```mermaid
flowchart TD
    AA(("Algorithm<br/>Analysis")) --> T(("Time"))
    AA --> S(("Space"))
```

### Time

How the amount of computational work grows.

### Space

How the amount of memory required grows.

The goal is not to measure one particular computer.

Instead, we want to understand the **growth behavior of the algorithm itself**.

---

## 8. ⏱️ Time Taken vs. Time Complexity

These are related, but they are **not the same thing**.

### Actual Time Taken

Actual execution time can depend on:

* CPU speed
* Hardware
* Operating system
* Compiler
* Programming language implementation
* System load

For example, the same algorithm might take different amounts of time on two different computers.

---

### Time Complexity

**Time complexity describes how the amount of computational work grows as the input size `n` increases.**

It does **not** mean:

> "This algorithm takes exactly 2 seconds."

Instead, it describes a growth pattern.

Suppose two machines perform the same type of work:

```text
Machine A → 100n units of work
Machine B →  10n units of work
```

The actual amount of work differs by a constant factor.

But both have the same growth pattern:

```text
O(n)
```

So:

> **Time complexity describes growth, not stopwatch time.**

---

## 9. 💾 Space Complexity

**Space complexity describes how an algorithm's memory requirements grow as the input size `n` increases.**

Memory may be needed for:

* Input data
* Data structures
* Temporary values
* Additional arrays
* Recursion call stack

It is useful to distinguish between **total space** and **auxiliary space**.

### Total Space

The total memory required by the algorithm, including the input.

### Auxiliary Space

The additional memory required by the algorithm beyond the input itself.

For example:

```text
An algorithm uses only a fixed number of extra variables
                    ↓
Additional memory does not grow with n
                    ↓
Auxiliary Space = O(1)
```

If an algorithm creates additional storage proportional to `n`:

```text
Input size increases
        ↓
Additional storage increases proportionally
        ↓
Auxiliary Space = O(n)
```

---

## 10. 📈 Asymptotic Analysis

**Asymptotic analysis** studies how an algorithm behaves as the input size becomes very large.

Instead of worrying about exact operation counts, we focus on the **rate at which the work grows**.

Consider:

```text
3n² + 5n + 10
```

When `n` becomes very large, the `n²` term grows much faster than the other terms.

Therefore, the dominant growth is:

```text
n²
```

So we describe the expression as:

```text
O(n²)
```

For asymptotic analysis, we generally ignore:

* Constant multipliers
* Lower-order terms
* Constant terms

---

## 11. 📊 Big O Notation

**Big O notation, `O(g(n))`, represents an asymptotic upper bound on growth.**

In practical algorithm analysis, Big O is frequently used when discussing worst-case growth.

However:

> **Big O does not inherently mean "worst case."**

These are separate ideas.

### Case Analysis

An algorithm may be studied under:

```text
Best Case
Average Case
Worst Case
```

### Asymptotic Notation

We may use:

```text
O(...)
Ω(...)
Θ(...)
o(...)
ω(...)
```

The two concepts should not be confused.

---

### Simplifying Big O

Consider:

```text
3n³ + 4n² + 5n + 6
```

#### Step 1 — Identify the dominant term

```text
3n³
```

#### Step 2 — Ignore the constant multiplier

```text
n³
```

Therefore:

```text
O(n³)
```

The lower-order terms do not determine the growth rate for very large `n`.

---

## 12. 🔣 Other Asymptotic Notations

Big O is the most commonly encountered notation at this stage, but there are other useful bounds.

### Big O — `O`

Represents an **asymptotic upper bound**.

Informally:

```text
f(n) does not eventually grow faster than
a constant multiple of g(n).
```

---

### Big Omega — `Ω`

Represents an **asymptotic lower bound**.

Informally:

```text
f(n) eventually grows at least as fast as
a constant multiple of g(n).
```

It should **not automatically be interpreted as "best case."**

---

### Big Theta — `Θ`

Represents an **asymptotically tight bound**.

If:

```text
f(n) = Θ(g(n))
```

then `g(n)` describes the growth rate from both the upper-bound and lower-bound perspectives.

Informally:

```text
f(n) and g(n) grow at the same asymptotic rate.
```

---

### Little o — `o`

Represents a **strict upper bound**.

If:

```text
f(n) = o(g(n))
```

then `f(n)` grows strictly slower than `g(n)`.

For example:

```text
n² = o(n³)
```

---

### Little Omega — `ω`

Represents a **strict lower bound**.

If:

```text
f(n) = ω(g(n))
```

then `f(n)` grows strictly faster than `g(n)`.

> **For now, focus primarily on `O`, `Ω`, and `Θ`. Little `o` and `ω` are useful notation to recognize, but they are less important for basic algorithm analysis.**

---

## 13. ✂️ Simplifying Complexity Expressions

Two rules appear constantly in complexity analysis.

### Rule 1 — Drop Constant Multipliers

```text
5n → O(n)
```

```text
100n² → O(n²)
```

The constant multiplier does not change the growth class.

---

### Rule 2 — Keep the Dominant Term

```text
n² + n → O(n²)
```

```text
n³ + n² + n → O(n³)
```

```text
5n³ + 10n² + 50 → O(n³)
```

The term that grows fastest dominates as `n` becomes large.

---

## 14. ➡️ Sequential Operations

When separate operations happen **one after another**, their complexities are added.

Suppose an algorithm performs:

```text
Task A → O(n)

then

Task B → O(n)
```

Total:

```text
O(n) + O(n)
= O(2n)
= O(n)
```

If the operations are:

```text
Task A → O(n²)

then

Task B → O(n)
```

Total:

```text
O(n²) + O(n)
```

The dominant term is `n²`:

```text
O(n²)
```

### General Idea

> **Sequential complexities are added, then simplified to the dominant growth rate.**

---

## 15. 🪆 Nested Operations

When one operation is repeated inside another, the number of executions can multiply.

Suppose:

```text
Outer process → n times
        │
        └── Inner process → n times
```

Total work:

```text
n × n
= n²
```

Therefore:

```text
O(n²)
```

However, do **not** assume that every nested structure is automatically `O(n²)`.

You must first determine how many times each part actually executes.

---

## 16. 🪜 A Variable-Step Example

Consider an algorithm where:

```text
The outer process advances by k each time
The inner process executes k times per outer iteration
```

If `k` is a positive constant, the outer process runs approximately:

```text
n / k
```

times.

The inner process runs:

```text
k
```

times for each outer iteration.

Therefore:

```text
Total work
= (n / k) × k
= n
```

So the overall complexity is:

```text
O(n)
```

### Important Lesson

> **Do not determine complexity simply by looking at whether operations are nested. Count how many times they actually execute.**

---

## 17. 🏷️ Common Complexity Classes

A commonly encountered growth hierarchy is:

```text
O(1)
   ↓
O(log n)
   ↓
O(n)
   ↓
O(n log n)
   ↓
O(n²)
   ↓
O(2ⁿ)
```

For sufficiently large `n`, each class generally grows faster than the one above it.

---

### O(1) — Constant

The amount of work does not grow with the input size.

Example:

```text
Access one known position in a data structure
```

The operation takes a constant amount of work.

```text
O(1)
```

---

### O(log n) — Logarithmic

The amount of work grows logarithmically.

A common example is **binary search**.

Binary search repeatedly reduces the remaining search range, approximately:

```text
n
↓
n / 2
↓
n / 4
↓
n / 8
↓
...
```

Because the search space is repeatedly divided, the number of steps grows approximately as:

```text
log₂(n)
```

Therefore:

```text
O(log n)
```

**Important:** Binary search requires suitable ordered data, such as a sorted array.

---

### O(n) — Linear

The amount of work grows directly with `n`.

Example:

```text
Check each element one by one
```

For `n` elements, the algorithm may need to inspect approximately `n` elements.

Therefore:

```text
O(n)
```

A linear search is a common example.

---

### O(n log n) — Linearithmic

A common complexity for efficient comparison-based sorting algorithms.

**Merge sort** is a standard example.

Conceptually:

```text
Divide the data
      ↓
Divide again
      ↓
Continue dividing
      ↓
Approximately log n levels
      ↓
Perform approximately n work at each level
```

Therefore:

```text
O(n log n)
```

---

### O(n²) — Quadratic

The amount of work grows approximately with the square of `n`.

A common pattern is:

```text
n operations
    ×
n operations
```

giving:

```text
n²
```

Therefore:

```text
O(n²)
```

Bubble sort is a common example with `O(n²)` worst-case time complexity.

---

### O(2ⁿ) — Exponential

The amount of work can grow extremely quickly as `n` increases.

A common source is a recursive brute-force algorithm that creates multiple branches for each input element.

Such algorithms can become impractical even for moderately sized inputs.

> `O(2ⁿ)` is a common exponential pattern, not a property of every recursive algorithm.

---

## 18. 🧪 Worked Complexity Examples

The following examples focus on the **logic of the operation**, not programming syntax.

### Example 1 — Constant

An algorithm accesses one known element regardless of how many elements exist.

```text
One fixed operation
        ↓
       O(1)
```

---

### Example 2 — Linear

An algorithm checks every element once.

```text
n elements
    ↓
Approximately n checks
    ↓
O(n)
```

---

### Example 3 — Quadratic

An algorithm compares every element with every other element using two full passes over the data.

```text
n × n
  ↓
n²
  ↓
O(n²)
```

---

### Example 4 — Logarithmic

An algorithm repeatedly divides the remaining problem size by two.

```text
n → n/2 → n/4 → n/8 → ...
```

The number of reductions is proportional to:

```text
log₂(n)
```

Therefore:

```text
O(log n)
```

---

## 19. 🔁 Space Complexity and Recursion

Recursive algorithms can use additional memory because each active recursive call requires a **stack frame**.

Conceptually:

```text
Call 1
  ↓
Call 2
  ↓
Call 3
  ↓
Call 4
```

At the deepest point, all currently active calls occupy the call stack.

If the maximum recursion depth grows proportionally with `n`:

```text
Maximum active calls ∝ n
```

then:

```text
Auxiliary Space = O(n)
```

The important rule is:

> **For recursion, auxiliary space is determined by the maximum number of simultaneously active calls.**

It is not simply the total number of calls created throughout the entire execution.

---

## 20. 🧮 Recurrence Relations

A **recurrence relation** describes the running time of a recursive algorithm in terms of smaller versions of the same problem.

For example, a recursive algorithm might divide a problem into smaller subproblems:

```text
Problem of size n
       │
   ┌───┴───┐
   ▼       ▼
Smaller  Smaller
problem  problem
```

Its running time can then be described using a recurrence.

A general divide-and-conquer recurrence can look like:

```text
T(n) = aT(bn) + f(n)
```

where:

* `T(n)` represents the running time for input size `n`
* `a` represents the number of recursive subproblems
* `bn` represents the size of each smaller problem
* `f(n)` represents work performed outside the recursive calls

Common techniques for solving recurrences include:

* Expansion
* Substitution
* Recurrence formulas
* Master Theorem for appropriate forms

At this stage, the important idea is:

> **A recurrence describes how recursive work grows as the problem is repeatedly broken down.**

Do not memorize formulas without understanding where the recurrence comes from.

---

## 21. ⚖️ Best, Average, and Worst Case

The same algorithm can behave differently depending on the input.

Consider searching for a value in:

```text
[10, 20, 30, 40, 50]
```

If we search for `10`, the desired value is found immediately.

If we search for `50`, more elements must be checked.

If we search for a value that does not exist, the entire collection may need to be checked.

Therefore, we can discuss:

### Best Case

The input produces the least amount of work.

### Average Case

The input produces a typical or expected amount of work under a specified assumption about inputs.

### Worst Case

The input produces the greatest amount of work.

These are **case analyses**.

They should not be confused with asymptotic notation:

```text
Case analysis:
Best / Average / Worst

Asymptotic bounds:
O / Ω / Θ / o / ω
```

For example, an algorithm's worst-case complexity can be described using Big O, but **Big O itself does not mean "worst case."**

---

## 22. 📋 Big O Summary

| Complexity   | Growth       | Typical Example                       |
| ------------ | ------------ | ------------------------------------- |
| `O(1)`       | Constant     | Accessing one known element           |
| `O(log n)`   | Logarithmic  | Binary search                         |
| `O(n)`       | Linear       | Linear search                         |
| `O(n log n)` | Linearithmic | Merge sort                            |
| `O(n²)`      | Quadratic    | Bubble sort                           |
| `O(2ⁿ)`      | Exponential  | Some recursive brute-force algorithms |

For sufficiently large input sizes:

```text
O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(2ⁿ)
```

This represents **growth rate**, not exact execution time.

---

## 🔑 Key Takeaways

* **DSA** stands for Data Structures and Algorithms.
* Data structures organize and store data.
* Algorithms describe logical steps for solving problems.
* An algorithm should be finite, definite, effective, well-specified, language-independent, and reasonably efficient.
* Data structures can broadly be classified as **linear** and **non-linear**.
* **Algorithm analysis** studies how resource requirements grow as input size increases.
* **Time complexity** describes the growth of computational work.
* **Space complexity** describes the growth of memory requirements.
* Actual execution time depends on hardware and other environmental factors.
* **Asymptotic analysis** focuses on growth for large input sizes.
* Big O represents an **asymptotic upper bound**.
* Big Omega represents a lower bound.
* Big Theta represents a tight asymptotic bound.
* Little `o` and `ω` represent strict upper and lower bounds.
* Constant multipliers and lower-order terms are ignored when simplifying asymptotic growth.
* Sequential operations are added; nested operations require careful analysis of actual iteration counts.
* Common growth classes include `O(1)`, `O(log n)`, `O(n)`, `O(n log n)`, `O(n²)`, and `O(2ⁿ)`.
* Recursive algorithms use call-stack space according to their maximum active recursion depth.
* Recurrence relations describe the growth of recursive algorithms.
* Best, average, and worst case are different concepts from asymptotic notation.
* **Complexity describes growth, not stopwatch time.**

---

⬅️ **Previous:** [Chapter 2 — Flow of Program](../../02-flow-of-program/2.1-notes/) &nbsp;|&nbsp; 🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** [Chapter 4 — Introduction to Java](../../04-intro-to-java/4.1-notes/) ➡️

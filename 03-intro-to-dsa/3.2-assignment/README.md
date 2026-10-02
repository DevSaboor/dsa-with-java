# 🧠 Assignment — Introduction to DSA, Time & Space Complexity

This assignment focuses on data structures, algorithms, complexity analysis, Big O, and basic recursion-space concepts.
---

## Exercise 1 — Data Structures & Algorithms

### Questions

1. What is a data structure?
2. What is an algorithm?
3. Give **three characteristics** of a good algorithm.
4. Give two examples each of:

   * Linear data structures
   * Non-linear data structures

<details>
<summary>Answer</summary>

### 1. Data Structure

A **data structure** is a systematic way of organizing and storing data so that it can be accessed and modified effectively.

### 2. Algorithm

An **algorithm** is a finite sequence of well-defined and unambiguous steps used to solve a problem or perform a task.

### 3. Characteristics

Any three of the following:

* Finite
* Definite / unambiguous
* Effective
* Well-specified input and output
* Language-independent
* Efficient
* Understandable

### 4. Examples

**Linear:**

* Array
* Linked List

**Non-linear:**

* Tree
* Graph

</details>

---

## Exercise 2 — Time vs. Space Complexity

### Questions

Explain the difference between:

* Time complexity
* Space complexity

Also explain why time complexity is not the same as measuring execution time in seconds.

<details>
<summary>Answer</summary>

**Time complexity** describes how the amount of computational work grows as the input size `n` increases.

**Space complexity** describes how the memory requirements grow as `n` increases.

Time complexity is not a measurement in seconds because actual execution time can depend on:

* Hardware
* CPU speed
* Operating system
* Compiler
* System load
* Programming language implementation

Two computers can perform the same algorithm in different amounts of time while the algorithm still has the same asymptotic complexity.

For example:

```text
Machine A → 100n units of work
Machine B → 10n units of work
```

Both have the same growth pattern:

```text
O(n)
```

</details>

---

## Exercise 3 — Simplify the Complexity

### Question

Determine the Big O complexity of each expression.

### A

```text
5n + 20
```

### B

```text
3n² + 7n + 100
```

### C

```text
10n³ + 4n² + 50n + 1
```

### D

```text
n² + n³ + 500
```

<details>
<summary>Answer</summary>

### A

```text
5n + 20
→ O(n)
```

### B

```text
3n² + 7n + 100
→ O(n²)
```

### C

```text
10n³ + 4n² + 50n + 1
→ O(n³)
```

### D

```text
n² + n³ + 500
→ O(n³)
```

The general rules are:

* Ignore constant multipliers.
* Keep the dominant term.

</details>

---

## Exercise 4 — Identify the Complexity

Determine the time complexity of each situation.

### A

An algorithm performs one fixed operation regardless of the number of input elements.

### B

An algorithm checks every element once.

### C

An algorithm performs `n` operations, and for each of those operations it performs another `n` operations.

### D

An algorithm repeatedly divides the remaining problem size by 2.

<details>
<summary>Answer</summary>

### A

```text
O(1)
```

Constant work.

### B

```text
O(n)
```

The work grows directly with the number of elements.

### C

```text
O(n²)
```

The total work is:

```text
n × n = n²
```

### D

```text
O(log n)
```

The problem size is repeatedly divided by 2.

</details>

---

## Exercise 5 — Sequential Operations

An algorithm performs two tasks one after another:

```text
Task A → O(n)

Task B → O(n)
```

What is the overall complexity?

Now consider:

```text
Task A → O(n²)

Task B → O(n)
```

What is the overall complexity?

<details>
<summary>Answer</summary>

### First Case

```text
O(n) + O(n)
= O(2n)
= O(n)
```

### Second Case

```text
O(n²) + O(n)
```

The dominant term is `n²`.

Therefore:

```text
O(n²)
```

</details>

---

## Exercise 6 — Nested Operations

An algorithm has the following structure:

```text
Repeat n times:
    Repeat n times:
        Perform one constant-time operation
```

Determine the time complexity and explain your reasoning.

<details>
<summary>Answer</summary>

The outer process runs `n` times.

For each outer iteration, the inner process also runs `n` times.

Therefore:

```text
n × n
= n²
```

So the time complexity is:

```text
O(n²)
```

</details>

---

## Exercise 7 — Variable Step Size

Consider an algorithm where:

```text
The outer process advances by k each time.
The inner process performs k operations per outer iteration.
```

Assume `k` is a positive constant.

Determine the overall time complexity.

Show your reasoning.

<details>
<summary>Answer</summary>

The outer process executes approximately:

```text
n / k
```

times.

The inner process executes:

```text
k
```

times per outer iteration.

Therefore:

```text
Total work
= (n / k) × k
= n
```

So:

```text
O(n)
```

The important lesson is that nested operations do not automatically mean `O(n²)`.

</details>

---

## Exercise 8 — Asymptotic Notation

Answer briefly:

1. What does `O(g(n))` represent?
2. What does `Ω(g(n))` represent?
3. What does `Θ(g(n))` represent?
4. What is the main difference between Big O and Big Theta?
5. Is Big O automatically the same thing as worst-case complexity?

<details>
<summary>Answer</summary>

1. `O(g(n))` represents an **asymptotic upper bound**.
2. `Ω(g(n))` represents an **asymptotic lower bound**.
3. `Θ(g(n))` represents an **asymptotically tight bound**.
4. Big O provides an upper bound, while Big Theta provides both an upper and lower bound of the same asymptotic order.
5. **No.** Big O is a mathematical upper-bound notation. It is frequently used to describe worst-case growth, but Big O itself does not mean "worst case."

</details>

---

## Exercise 9 — Recursion and Space

Imagine an algorithm that repeatedly calls itself with a problem that is one unit smaller each time:

```text
Problem(n)
    ↓
Problem(n - 1)
    ↓
Problem(n - 2)
    ↓
...
Problem(1)
```

Determine:

* Time complexity
* Auxiliary space complexity

Explain why the space complexity has that growth.

<details>
<summary>Answer</summary>

The algorithm performs approximately `n` levels of recursive work.

Therefore:

```text
Time Complexity: O(n)
```

At the deepest point, approximately `n` calls are active on the call stack.

Therefore:

```text
Auxiliary Space: O(n)
```

The space complexity comes from the **maximum recursion depth**, not simply the total number of calls made throughout the execution.

</details>

---

## Exercise 10 — Complexity Identification

Match each situation with its most appropriate complexity.

| Situation                                                   | Complexity |
| ----------------------------------------------------------- | ---------- |
| Accessing one known element                                 | ?          |
| Binary search                                               | ?          |
| Checking every element sequentially                         | ?          |
| Merge sort                                                  | ?          |
| Two operations each running `n` times in a nested structure | ?          |
| A typical exponential brute-force algorithm                 | ?          |

<details>
<summary>Answer</summary>

| Situation                                                   | Complexity   |
| ----------------------------------------------------------- | ------------ |
| Accessing one known element                                 | `O(1)`       |
| Binary search                                               | `O(log n)`   |
| Checking every element sequentially                         | `O(n)`       |
| Merge sort                                                  | `O(n log n)` |
| Two operations each running `n` times in a nested structure | `O(n²)`      |
| A typical exponential brute-force algorithm                 | `O(2ⁿ)`      |

</details>

---

## Exercise 11 — Best, Average, and Worst Case

Suppose an algorithm searches for a particular value in a collection of `n` elements.

Explain the difference between:

* Best case
* Average case
* Worst case

Then explain why these terms should not simply be treated as synonyms for:

* `O`
* `Ω`
* `Θ`

<details>
<summary>Answer</summary>

### Best Case

The input causes the algorithm to perform the least amount of work.

### Average Case

The input causes an expected or typical amount of work under a specified input assumption.

### Worst Case

The input causes the algorithm to perform the greatest amount of work.

These describe **different input situations**.

`O`, `Ω`, and `Θ` are **asymptotic mathematical bounds**:

* `O` → upper bound
* `Ω` → lower bound
* `Θ` → tight bound

Therefore:

```text
Best / Average / Worst
        ≠
O / Ω / Θ
```

They can be used together, but they describe different concepts.

</details>
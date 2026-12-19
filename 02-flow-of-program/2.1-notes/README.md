# 🔀 Flow of Program: Flowcharts & Pseudocode

## 1. 📊 Flowcharts

### What is a Flowchart?

A **flowchart** is a visual representation of an algorithm or process.

It uses standard symbols to show:

* where the algorithm starts and ends
* input and output
* processing steps
* decisions
* the direction of execution

---

### Flowchart Symbols

| Symbol             | Shape         | Purpose                                                            |
| ------------------ | ------------- | ------------------------------------------------------------------ |
| **Start / Stop**   | Oval          | Marks the beginning or end of an algorithm.                        |
| **Input / Output** | Parallelogram | Represents reading input or displaying output.                     |
| **Process**        | Rectangle     | Represents a calculation, assignment, or other processing step.    |
| **Decision**       | Diamond       | Represents a condition with branches such as Yes/No or True/False. |
| **Flow Line**      | Arrow         | Shows the direction in which the algorithm proceeds.               |

#### Basic Flowchart Structure

```mermaid
flowchart TD
    S(["START"]) --> I[/"INPUT"/]
    I --> P["PROCESS"]
    P --> C{"CONDITION"}
    C -- "YES" --> Y["ACTION (YES)"]
    C -- "NO" --> N["ACTION (NO)"]
    Y --> E(["STOP"])
    N --> E
```

---

### Flowchart Example — Salary Bonus

#### Problem

Take a salary as input.

* If the salary is greater than `10,000`, add a `2,000` bonus.
* Otherwise, add a `1,000` bonus.
* Display the resulting salary.

#### Flowchart

```mermaid
flowchart TD
    S(["START"]) --> R[/"Read SALARY"/]
    R --> C{"SALARY > 10000 ?"}
    C -- "YES" --> A["SALARY := SALARY + 2000"]
    C -- "NO" --> B["SALARY := SALARY + 1000"]
    A --> W[/"Write SALARY"/]
    B --> W
    W --> E(["EXIT"])
```

---

### Flowchart Example — Prime Number Check

A **prime number** is a number greater than `1` that is divisible only by `1` and itself.

A basic prime-checking algorithm tests possible divisors from `2` up to `N - 1`.

```mermaid
flowchart TD
    S(["START"]) --> R[/"Read N"/]
    R --> A{"N <= 1 ?"}
    A -- "YES" --> W1[/"Write 'Neither prime nor composite'"/]
    W1 --> X1(["EXIT"])
    A -- "NO" --> C0["C := 2"]
    C0 --> B{"C < N ?"}
    B -- "NO" --> W2[/"Write 'Prime'"/]
    W2 --> X2(["EXIT"])
    B -- "YES" --> D{"N MOD C = 0 ?"}
    D -- "YES" --> W3[/"Write 'Not Prime'"/]
    W3 --> X3(["EXIT"])
    D -- "NO" --> I1["C := C + 1"]
    I1 --> B
```

---

## 2. 📝 Pseudocode

### What is Pseudocode?

**Pseudocode** is a human-readable way of describing an algorithm without following the exact syntax of a programming language.

It focuses on **logic and steps**, not programming-language rules.

Pseudocode can be converted into an actual programming language later.

---

### Formal Pseudocode Conventions

For this course, formal algorithms generally follow these conventions:

| Convention     | Format                  |
| -------------- | ----------------------- |
| Steps          | `Step-1`, `Step-2`, ... |
| Assignment     | `:=`                    |
| Variable names | CAPITAL LETTERS         |
| Input          | `Read:`                 |
| Output         | `Write:`                |
| Comments       | `[Comment]`             |
| Completion     | `EXIT`                  |
| Array indexing | 1-based, e.g. `DATA[1]` |

> **Important:** Keep the formal pseudocode notation separate from programming-language syntax. In particular, do not replace `:=` with `=` when writing a formal algorithm.

---

### Pseudocode Example — Salary Bonus

```text
Step-1  Start
Step-2  Read: SALARY
Step-3  If SALARY > 10000, then go to Step-4; otherwise go to Step-5.
Step-4  Set SALARY := SALARY + 2000 and go to Step-6.
Step-5  Set SALARY := SALARY + 1000.
Step-6  Write: SALARY
Step-7  EXIT
```

---

### Pseudocode Example — Basic Prime Check

```text
Step-1  Start
Step-2  Read: N
Step-3  If N <= 1, then go to Step-4; otherwise set C := 2 and go to Step-5.
Step-4  Write: "Neither prime nor composite" and go to Step-9.
Step-5  If C < N, then go to Step-6; otherwise go to Step-8.
Step-6  If N MOD C = 0, then go to Step-7; otherwise go to Step-5 after setting C := C + 1.
Step-7  Write: "Not Prime" and go to Step-9.
Step-8  Write: "Prime"
Step-9  EXIT
```

The exact wording of formal algorithms may vary slightly depending on the textbook or question, but the **notation and conventions** should remain consistent.

---

## 3. ⚡ Optimizing the Prime Number Check

The basic prime-checking algorithm may perform many unnecessary checks.

We can reduce the work by observing how factors occur in pairs.

### Factor Observation

Consider `36`:

```text
1 × 36 = 36
2 × 18 = 36
3 × 12 = 36
4 ×  9 = 36
6 ×  6 = 36   ← √36
9 ×  4 = 36   ← repeated pair
12 × 3 = 36   ← repeated pair
18 × 2 = 36   ← repeated pair
36 × 1 = 36   ← repeated pair
```

The factor pairs begin repeating after `√N`.

For any composite number `N`, if it has a factor larger than `√N`, the corresponding factor in the pair must be smaller than `√N`.

Therefore, if no divisor is found up to `√N`, there is no need to continue checking.

---

### Optimization Rule

Instead of checking:

```text
C = 2
C = 3
C = 4
...
C = N - 1
```

we only check while:

```text
C × C <= N
```

This is equivalent to checking up to `√N`, without needing to calculate the square root explicitly.

---

### Example — N = 17

#### Basic approach

Potential divisors:

```text
2, 3, 4, 5, ..., 16
```

That is **15 checks**.

#### Optimized approach

Check while:

```text
C × C <= 17
```

Possible values of `C`:

```text
C = 2  → 4 <= 17
C = 3  → 9 <= 17
C = 4  → 16 <= 17
C = 5  → 25 <= 17 → False
```

Only **3 divisibility checks** are required.

---

### Example — Large N

For:

```text
N = 23,456,786,543
```

The basic approach may require billions of potential divisor checks.

The optimized approach only checks up to approximately:

```text
√N ≈ 153,156
```

This illustrates why choosing a better algorithm matters as input size increases.

---

## 4. 📐 Optimized Prime Check — Formal Pseudocode

```text
Step-1  Start
Step-2  Read: N
Step-3  If N <= 1, then go to Step-4; otherwise set C := 2 and go to Step-5.
Step-4  Write: "Neither prime nor composite" and go to Step-9.
Step-5  If C × C <= N, then go to Step-6; otherwise go to Step-8.
Step-6  If N MOD C = 0, then go to Step-7; otherwise set C := C + 1 and go to Step-5.
Step-7  Write: "Not Prime" and go to Step-9.
Step-8  Write: "Prime"
Step-9  EXIT
```

---

## 5. 🔍 Dry Run — Optimized Prime Check

A **dry run** means manually tracing an algorithm step by step using a specific input.

### Example — N = 36

Initial values:

```text
N = 36
C = 2
```

Check:

```text
C × C <= N
2 × 2 <= 36
4 <= 36
→ True
```

Then:

```text
N MOD C = 0
36 MOD 2 = 0
→ True
```

Therefore:

```text
Write: "Not Prime"
EXIT
```

The algorithm stops as soon as a divisor is found.

---

### Example — N = 17

Initial values:

```text
N = 17
C = 2
```

#### Step 1

```text
2 × 2 <= 17
4 <= 17
→ True

17 MOD 2 = 0
→ False

C := 3
```

#### Step 2

```text
3 × 3 <= 17
9 <= 17
→ True

17 MOD 3 = 0
→ False

C := 4
```

#### Step 3

```text
4 × 4 <= 17
16 <= 17
→ True

17 MOD 4 = 0
→ False

C := 5
```

#### Step 4

```text
5 × 5 <= 17
25 <= 17
→ False
```

The loop condition fails.

Therefore:

```text
Write: "Prime"
EXIT
```

---

## 6. ⏱️ Basic vs. Optimized Prime Check

| Algorithm             | Worst-Case Time | Main Idea                                  |
| --------------------- | --------------: | ------------------------------------------ |
| Basic prime check     |          `O(N)` | Checks potential divisors up to `N - 1`.   |
| Optimized prime check |         `O(√N)` | Checks potential divisors only up to `√N`. |

The optimized algorithm performs substantially fewer checks as `N` becomes large.

> **Note:** Big O and other complexity concepts will be studied in more detail in the **Introduction to DSA** chapter.

---

## 🔑 Key Takeaways

* **Flowcharts** represent algorithms visually using standard symbols.
* **Pseudocode** describes algorithm logic without programming-language syntax.
* Formal pseudocode in this course uses conventions such as `Step-1`, `:=`, CAPITAL variable names, `Read:`, `Write:`, bracketed comments, and `EXIT`.
* The **modulo operation** gives the remainder after division.
* A number is prime if it is greater than `1` and has no divisor other than `1` and itself.
* Factor pairs repeat after `√N`, allowing the prime-checking algorithm to stop there.
* The basic prime check has **O(N)** worst-case time.
* The optimized version has **O(√N)** worst-case time.
* A **dry run** traces an algorithm manually for a specific input.

---

⬅️ **Previous:** [Chapter 1 — Introduction to Programming](../../01-intro-to-programming/1.1-notes/) &nbsp;|&nbsp; 🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** [Chapter 3 — Introduction to DSA](../../03-intro-to-dsa/3.1-notes/) ➡️

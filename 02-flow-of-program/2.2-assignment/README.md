# 📝 Assignment — Flow of Program

## Q1. 🔢 Even Numbers from 1 to N

### Goal

Practice writing a simple algorithm using input, a loop, a condition, and output.

### Task

Write a **formal pseudocode algorithm** that:

1. Reads `N`.
2. Finds all even numbers from `1` to `N`.
3. Writes each even number.

For:

```text
N = 10
```

The output should be:

```text
2
4
6
8
10
```

<details>
<summary><b>Click to reveal the Answer</b></summary>

```text
Step-1  Start
Step-2  Read: N
Step-3  Set I := 1
Step-4  If I <= N, then go to Step-5; otherwise go to Step-8.
Step-5  If I MOD 2 = 0, then go to Step-6; otherwise go to Step-7.
Step-6  Write: I
Step-7  Set I := I + 1 and go to Step-4.
Step-8  EXIT
```

</details>

**What this teaches:**
Loops, conditions, modulo, input, and output.

---

## Q2. 🔍 Dry Run: Optimized Prime Check

### Goal

Practice tracing an algorithm manually.

### Task

Perform a complete dry run of the optimized prime-checking algorithm for:

```text
N = 25
```

Record:

* Every value of `C`.
* The result of `C × C <= N`.
* The result of `N MOD C = 0`.
* Changes to `C`.
* The final output.

<details>
<summary><b>Click to reveal the Answer</b></summary>

```text
N = 25
C = 2

2 × 2 <= 25
→ True

25 MOD 2 = 0
→ False

C := 3
```

```text
3 × 3 <= 25
→ True

25 MOD 3 = 0
→ False

C := 4
```

```text
4 × 4 <= 25
→ True

25 MOD 4 = 0
→ False

C := 5
```

```text
5 × 5 <= 25
→ True

25 MOD 5 = 0
→ True
```

Therefore:

```text
Write: "Not Prime"
EXIT
```

</details>

**What this teaches:**
Dry runs, loop conditions, modulo, and early termination.

---

## Q3. 🚧 Edge Case: N <= 1

### Goal

Understand why algorithms must handle special inputs.

### Task

Explain why the optimized prime-checking algorithm checks:

```text
N <= 1
```

before checking divisibility.

Then determine the output for:

```text
N = 1
N = 0
N = -5
```

<details>
<summary><b>Click to reveal the Answer</b></summary>

A prime number must be greater than `1`.

Therefore:

```text
N = 1   → Neither prime nor composite
N = 0   → Neither prime nor composite
N = -5  → Neither prime nor composite
```

The initial condition prevents these values from incorrectly reaching the main divisor-checking process.

</details>

**What this teaches:**
Input validation and edge-case handling.

---

## Q4. 📊 Flowchart Practice

### Task

Draw a flowchart for the following algorithm:

> Read a number `N`. If `N` is positive, write `"Positive"`. Otherwise, write `"Not Positive"`. Then exit.

Your flowchart must use:

* Start/Stop
* Input/Output
* Decision
* Flow arrows

<details>
<summary><b>Click to reveal the Answer</b></summary>

```mermaid
flowchart TD
    S(["START"]) --> R[/"Read N"/]
    R --> C{"N > 0 ?"}
    C -- "YES" --> P[/"Write 'Positive'"/]
    C -- "NO" --> Q[/"Write 'Not Positive'"/]
    P --> E(["EXIT"])
    Q --> E
```

</details>

**What this teaches:**
Translating simple logic into a flowchart.

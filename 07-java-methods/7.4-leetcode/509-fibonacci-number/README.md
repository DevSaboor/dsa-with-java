# 🧩 LeetCode #509 — Fibonacci Number

🔗 [Open on LeetCode](https://leetcode.com/problems/fibonacci-number/) · 🟢 Easy

## 🎯 Goal

Return `F(n)`, where each Fibonacci number is the sum of the two before it.

---

## 📋 Problem

```text
F(0) = 0
F(1) = 1
F(n) = F(n - 1) + F(n - 2)    for n > 1
```

### Example 1

```text
Input: n = 2
Output: 1
Explanation: F(2) = F(1) + F(0) = 1 + 0 = 1
```

### Example 2

```text
Input: n = 3
Output: 2
```

### Example 3

```text
Input: n = 4
Output: 3
```

**Constraint:** `0 <= n <= 30`

---

## 🧠 Concepts Practiced

* `for` loop with a counter
* Tracking **two previous values** at once
* Variable updates in the correct order
* Base cases

---

## 💡 Hints

**Hint 1 — Base cases.** `F(0)` and `F(1)` are just `n` itself. Return early for them.

**Hint 2 — Keep two variables.** To get the next number you only need the previous two. Call them `previous` and `current`.

**Hint 3 — Next value.** `next = previous + current`.

**Hint 4 — Slide forward.** After computing `next`, the old `current` becomes the new `previous`, and `next` becomes the new `current`. **Order matters**: if you overwrite too early, you lose a value.

**Hint 5 — How many times?** Start from `i = 2` and loop until `i == n`.

---

## 🔄 Trace for n = 5

```text
previous  current   next
   0         1       —      (start)
   1         1       1      i = 2
   1         2       2      i = 3
   2         3       3      i = 4
   3         5       5      i = 5   → return 5
```

---

## ⚠️ Important Detail

Writing `F(n) = F(n-1) + F(n-2)` as a **recursive method** is natural, but it recomputes the same values over and over and takes roughly `O(2^n)` time. The loop version computes each number exactly once. You'll meet this problem again in the recursion chapter, and then in dynamic programming.

---

## 📊 Complexity

* **Time:** `O(n)`
* **Space:** `O(1)`

---

## 🎯 Learning Objective

This problem teaches **state carried through a loop**, which is the idea behind many later algorithms, from sliding windows to dynamic programming.

▶️ Try it yourself first, then compare with [`Solution.java`](Solution.java).

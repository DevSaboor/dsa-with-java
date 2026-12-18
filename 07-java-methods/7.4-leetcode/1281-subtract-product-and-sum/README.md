# 🧩 LeetCode #1281 — Subtract the Product and Sum of Digits of an Integer

🔗 [Open on LeetCode](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/) · 🟢 Easy

## 🎯 Goal

Given an integer `n`, calculate the **sum of its digits** and the **product of its digits**, then return the difference:

```text
Product of digits - Sum of digits
```

---

## 📋 Problem

### Example 1

```text
Input: n = 234

Product of digits = 2 × 3 × 4 = 24
Sum of digits     = 2 + 3 + 4 = 9

Result = 24 - 9 = 15
```

### Example 2

```text
Input: n = 4421

Product of digits = 4 × 4 × 2 × 1 = 32
Sum of digits     = 4 + 4 + 2 + 1 = 11

Result = 32 - 11 = 21
```

**Constraint:** `1 <= n <= 10^5`

---

## 🧠 Concepts Practiced

* `%` modulo operator
* Integer division `/`
* `while` loop
* Accumulator variables
* Digit extraction

---

## 🔑 Key Technique

Process **one digit at a time**:

```text
234 % 10 → 4     (last digit)
234 / 10 → 23    (remove last digit)
```

Repeat until the number reaches `0`:

```text
234 → 23 → 2 → 0
```

---

## 💡 Hints

**Hint 1 — Two accumulators.** You need to track both a `sum` and a `product`. Think about what each one should start at.

**Hint 2 — Extract.** `n % 10` gives the last digit. Store it in a variable so you can use it twice.

**Hint 3 — Update.** Add the digit to the sum. Multiply the product by the digit.

**Hint 4 — Remove.** `n / 10` drops the last digit. Store it back into `n`.

**Hint 5 — Stop.** Keep going while `n` still has digits left.

---

## ⚠️ Important Detail

Why does `product` start at `1` and not `0`?

```text
0 × anything = 0
```

If `product` started at `0`, it would stay `0` forever. Every accumulator needs a starting value that does **not** disturb the operation: `0` for addition, `1` for multiplication.

---

## 📊 Complexity

If `n` has `d` digits:

* **Time:** `O(d)`
* **Space:** `O(1)`

---

## 🎯 Learning Objective

This is your first **digit-manipulation** problem. The `% 10` plus `/ 10` pattern shows up in almost every problem in this folder.

▶️ Try it yourself first, then compare with [`Solution.java`](Solution.java).

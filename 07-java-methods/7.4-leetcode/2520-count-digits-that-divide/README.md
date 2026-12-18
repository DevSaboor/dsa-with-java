# 🧩 LeetCode #2520 — Count the Digits That Divide a Number

🔗 [Open on LeetCode](https://leetcode.com/problems/count-the-digits-that-divide-a-number/) · 🟢 Easy

## 🎯 Goal

Count how many digits of `num` divide `num` evenly.

---

## 📋 Problem

A digit **divides** `num` if `num % digit == 0`. The same digit can appear more than once, and each occurrence is counted.

### Example 1

```text
Input: num = 7
Output: 1
Explanation: 7 divides itself.
```

### Example 2

```text
Input: num = 121
Output: 2
Explanation: 121 % 1 == 0 (counted twice), 121 % 2 != 0.
```

### Example 3

```text
Input: num = 1248
Output: 4
Explanation: 1, 2, 4 and 8 all divide 1248.
```

**Constraints:** `1 <= num <= 10^9`, and `num` contains no `0` digit.

---

## 🧠 Concepts Practiced

* Digit extraction with `% 10` and `/ 10`
* A counter variable
* `if` inside a `while` loop
* Remembering the original value

---

## 💡 Hints

**Hint 1 — You will destroy `num`.** Dividing by 10 in the loop shrinks `num` until it is `0`. But you still need the **original** value to test divisibility. What should you do before the loop starts?

**Hint 2 — Extract.** `num % 10` gives the current digit.

**Hint 3 — Test.** Is the *original* number divisible by that digit?

**Hint 4 — Count.** Increase a counter each time the answer is yes.

---

## ⚠️ Important Detail

Why is it safe to divide by `digit`?

The constraints guarantee `num` has **no zero digits**. If a `0` digit were allowed, `original % 0` would throw an `ArithmeticException`. Always read the constraints: they tell you which edge cases you can ignore.

---

## 📊 Complexity

If `num` has `d` digits:

* **Time:** `O(d)`
* **Space:** `O(1)`

---

## 🎯 Learning Objective

Same digit loop as #1281, but now the digit is used to **test a condition** instead of just accumulating, and you must keep a copy of the original value.

▶️ Try it yourself first, then compare with [`Solution.java`](Solution.java).

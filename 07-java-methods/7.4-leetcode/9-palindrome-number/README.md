# 🧩 LeetCode #9 — Palindrome Number

🔗 [Open on LeetCode](https://leetcode.com/problems/palindrome-number/) · 🟢 Easy · 🥇 Top Interview 150

## 🎯 Goal

Return `true` if the integer `x` reads the same forwards and backwards, otherwise `false`.

---

## 📋 Problem

### Example 1

```text
Input: x = 121
Output: true
```

### Example 2

```text
Input: x = -121
Output: false
Explanation: Reads 121- from right to left.
```

### Example 3

```text
Input: x = 10
Output: false
Explanation: Reads 01 from right to left.
```

**Constraint:** `-2^31 <= x <= 2^31 - 1`

**Follow-up:** can you solve it **without converting the integer to a String**?

---

## 🧠 Concepts Practiced

* Digit extraction and **digit reversal**
* Early-return edge cases
* Integer overflow awareness
* Why a smarter loop condition can beat the obvious approach

---

## 💡 Hints

**Hint 1 — Easy rejections first.** Can a negative number ever be a palindrome? What about a number like `10`, `100`, `1200`? Handle these before doing any work.

**Hint 2 — Reverse a number.** You already know how: pull off the last digit with `% 10`, and build the reversed number with `reversed = reversed * 10 + digit`.

**Hint 3 — Overflow trap.** The biggest `int` is `2147483647`. Its reverse is `7463847412`, which does **not** fit in an `int`. Reversing the whole number can overflow.

**Hint 4 — Only reverse half.** A palindrome's second half, reversed, equals its first half. So you only need to reverse digits until the reversed half is **at least as large** as what remains of `x`.

**Hint 5 — Compare.** For an even number of digits the two halves are equal. For an odd number of digits, the middle digit ends up in the reversed half, so drop it with `/ 10` before comparing.

---

## 🔄 How Half-Reversal Works

```text
x = 12321

x = 12321   reversedHalf = 0
x = 1232    reversedHalf = 1
x = 123     reversedHalf = 12
x = 12      reversedHalf = 123     ← reversedHalf > x, stop

odd digit count → compare x with reversedHalf / 10
12 == 123 / 10 = 12  ✅ palindrome
```

---

## ⚠️ Important Detail

Why `x % 10 == 0 && x != 0` → `false`?

A number ending in `0` would have to **start** with `0` to be a palindrome, and integers don't have leading zeros. The only exception is `0` itself.

---

## 📊 Complexity

If `x` has `d` digits:

* **Time:** `O(d)` (only half the digits are processed)
* **Space:** `O(1)`

---

## 🎯 Learning Objective

You get two lessons here: reversing digits (from the chapter 6 notes) and **thinking about overflow before it happens**, which connects directly to the `c <= n / c` trick in the prime-check method.

▶️ Try it yourself first, then compare with [`Solution.java`](Solution.java).

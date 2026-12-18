# 🧩 LeetCode #7 — Reverse Integer

🔗 [Open on LeetCode](https://leetcode.com/problems/reverse-integer/) · 🟡 Medium · 🔥 Stretch problem

## 🎯 Goal

Reverse the digits of a signed 32-bit integer. If the reversed value does not fit in a 32-bit signed integer, return `0`.

---

## 📋 Problem

### Example 1

```text
Input: x = 123
Output: 321
```

### Example 2

```text
Input: x = -123
Output: -321
```

### Example 3

```text
Input: x = 120
Output: 21
```

**Constraint:** `-2^31 <= x <= 2^31 - 1`

**Rule:** you may **not** use 64-bit integers (`long`) to dodge the overflow.

---

## 🧠 Concepts Practiced

* Digit reversal
* Negative numbers with `%` and `/` in Java
* **Detecting overflow before it happens**
* `Integer.MAX_VALUE` and `Integer.MIN_VALUE`

---

## 💡 Hints

**Hint 1 — You already know the loop.** Reversing an integer was a worked example in the control-flow chapter: `digit = x % 10`, then `result = result * 10 + digit`, then `x = x / 10`.

**Hint 2 — Negatives just work.** In Java, `-123 % 10` is `-3` and `-123 / 10` is `-12`. The sign carries through the loop, so you don't need a separate negative case.

**Hint 3 — The real problem is overflow.** `result * 10 + digit` can exceed `Integer.MAX_VALUE`, and by then it's too late: Java silently wraps around.

**Hint 4 — Check before you multiply.** Compare `result` against `Integer.MAX_VALUE / 10` **before** doing the `* 10`:

```text
result > MAX / 10                          → overflow for sure
result == MAX / 10 and digit > 7           → overflow (MAX ends in 7)
```

**Hint 5 — The negative side.** The same idea applies to `Integer.MIN_VALUE` (`-2147483648`), whose last digit is `8`.

---

## ⚠️ Important Detail

Why check **before** multiplying instead of after?

Once an `int` overflows it wraps to a wrong value, and that wrong value can look perfectly normal. You can't reliably tell afterwards. The only safe approach is to prove the next step is safe **before** taking it, the same idea as `c <= n / c` in `isPrime()`.

---

## 📊 Complexity

If `x` has `d` digits (at most 10):

* **Time:** `O(d)`
* **Space:** `O(1)`

---

## 🎯 Learning Objective

This is the chapter's boss problem. It combines digit manipulation with **safe arithmetic at the limits of a data type**, a skill that matters for every numeric algorithm that follows.

▶️ Try it yourself first, then compare with [`Solution.java`](Solution.java).

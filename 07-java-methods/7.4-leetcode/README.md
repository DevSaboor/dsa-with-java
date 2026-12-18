# 🧩 Methods — LeetCode Practice

LeetCode problems that fit what the **Java Methods** chapter (and the chapters before it) covered. No arrays or Strings are needed yet: every problem uses only numbers, loops, and conditions, so each is a good place to practise writing a clean method.

## 📋 Problems

| # | Problem | Difficulty | Main idea | Tag |
|---|---|---|---|---|
| [1281](1281-subtract-product-and-sum/) | Subtract the Product and Sum of Digits | 🟢 Easy | Digit extraction, accumulators | |
| [2520](2520-count-digits-that-divide/) | Count the Digits That Divide a Number | 🟢 Easy | Digit loop + condition | |
| [9](9-palindrome-number/) | Palindrome Number | 🟢 Easy | Digit reversal, overflow | 🥇 Top Interview 150 |
| [509](509-fibonacci-number/) | Fibonacci Number | 🟢 Easy | Loop with state | |
| [7](7-reverse-integer/) | Reverse Integer | 🟡 Medium | Safe overflow checks | 🔥 Stretch |

## 🛣️ Suggested Order

```text
1281 → 2520 → 509 → 9 → 7
```

Each one adds a single new idea on top of the previous.

## 📁 How Each Problem Folder Works

```text
<number>-<name>/
├── README.md        ← problem, hints, key idea, complexity
└── Solution.java    ← reference solution (try it yourself first!)
```

The README gives **progressive hints** instead of the answer, so you can unlock one hint at a time and stop as soon as you're unstuck.

## 🧰 Pattern Cheat Sheet

```text
last digit     →  n % 10
drop last      →  n / 10
build a number →  result = result * 10 + digit
accumulators   →  sum starts at 0, product starts at 1
```

# 📝 Java Methods — Assignment

## 📌 Instructions

- Write each solution in Java.
- Keep methods focused on one task.
- Test normal inputs and edge cases.
- Solutions are hidden in expandable sections for self-checking.

---

## Q1. ➕ Reusable Sum Method

Create a method `sum(int a, int b)` that returns the sum of two integers. Call it three times with different arguments and print the results.

<details>
<summary>Solution</summary>

```java
static int sum(int a, int b) {
    return a + b;
}

// Inside main():
System.out.println(sum(3, 4));
System.out.println(sum(10, 20));
System.out.println(sum(-5, 2));
```

Output:

```text
7
30
-3
```

</details>

## Q2. ↩️ `void` vs. Return Value

Write two methods:

1. `square(int n)` returns the square of `n`.
2. `printSquare(int n)` prints the square of `n` but returns no value.

Explain why this is invalid:

```java
// int result = printSquare(5);
```

<details>
<summary>Solution</summary>

```java
static int square(int n) {
    return n * n;
}

static void printSquare(int n) {
    System.out.println(n * n);
}
```

`square(5)` produces an `int` result. `printSquare(5)` performs an action and has no return value, so its result cannot be assigned to an `int` variable.

</details>

## Q3. 🔍 Trace Pass-by-Value

What does the following program print? Explain why.

```java
static void change(int x) {
    x = 50;
}

public static void main(String[] args) {
    int n = 10;
    change(n);
    System.out.println(n);
}
```

<details>
<summary>Solution</summary>

```text
10
```

The parameter `x` receives a copy of `n`'s value. Assigning `50` to `x` does not modify `n`.

</details>

## Q4. 🧺 Array Mutation vs. Reassignment

Predict the output of both calls.

```java
static void mutate(int[] a) {
    a[0] = 99;
}

static void reassign(int[] a) {
    a = new int[]{7, 8, 9};
}

public static void main(String[] args) {
    int[] values = {1, 2, 3};

    mutate(values);
    System.out.println(java.util.Arrays.toString(values));

    reassign(values);
    System.out.println(java.util.Arrays.toString(values));
}
```

<details>
<summary>Solution</summary>

```text
[99, 2, 3]
[99, 2, 3]
```

`mutate()` changes the shared array object. `reassign()` changes only its local parameter to refer to another array; the caller's `values` reference remains unchanged.

</details>

## Q5. 🔭 Scope and Shadowing

Find the output. Then explain why `fun()` does not print the local value declared in `main()`.

```java
class Example {
    static int x = 90;

    static void fun() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        System.out.println(x);

        int x = 40;
        System.out.println(x);

        fun();
    }
}
```

<details>
<summary>Solution</summary>

```text
90
40
90
```

The local variable `x` shadows the field only within `main()`'s scope. The separate method `fun()` resolves `x` to the class-level static field.

</details>

## Q6. 🎒 Varargs

Write a method `sumAll(int... values)` that returns the sum of any number of integers. It must return `0` when called with no arguments.

Test:

- `sumAll(1, 2, 3)` → `6`
- `sumAll(10, -5)` → `5`
- `sumAll()` → `0`

<details>
<summary>Solution</summary>

```java
static int sumAll(int... values) {
    int total = 0;

    for (int value : values) {
        total += value;
    }

    return total;
}
```

The varargs parameter is treated as an array. An empty call supplies an empty array, so the initial total of `0` is returned.

</details>

## Q7. 🔀 Method Overloading

Create overloaded `area()` methods for:

- A square: one `double` parameter.
- A rectangle: two `double` parameters.

Explain why two methods with identical parameter lists but different return types cannot be overloaded.

<details>
<summary>Solution</summary>

```java
static double area(double side) {
    return side * side;
}

static double area(double length, double width) {
    return length * width;
}
```

The parameter lists differ in their number of parameters. Java cannot choose an overload using only the return type because the call's parameter list must identify an applicable method.

</details>

## Q8. 🧮 Prime Checking Method

Write `isPrime(int n)` that returns `false` for numbers less than or equal to `1`, and otherwise checks for factors only up to the square root of `n`.

Test with `-3`, `0`, `1`, `2`, `9`, and `17`.

<details>
<summary>Solution</summary>

```java
static boolean isPrime(int n) {
    if (n <= 1) {
        return false;
    }

    for (int c = 2; c <= n / c; c++) {
        if (n % c == 0) {
            return false;
        }
    }

    return true;
}
```

Expected results:

| Input | Result |
|---:|---|
| `-3` | `false` |
| `0` | `false` |
| `1` | `false` |
| `2` | `true` |
| `9` | `false` |
| `17` | `true` |

</details>

## Q9. 💪 Three-Digit Armstrong Number

Create `isArmstrong(int n)` that checks whether a three-digit number equals the sum of the cubes of its digits. Use the method to print all three-digit Armstrong numbers.

<details>
<summary>Solution</summary>

```java
static boolean isArmstrong(int n) {
    if (n < 100 || n > 999) {
        return false;
    }

    int original = n;
    int sum = 0;

    while (n > 0) {
        int digit = n % 10;
        sum += digit * digit * digit;
        n /= 10;
    }

    return sum == original;
}

public static void main(String[] args) {
    for (int n = 100; n <= 999; n++) {
        if (isArmstrong(n)) {
            System.out.print(n + " ");
        }
    }
}
```

Expected output:

```text
153 370 371 407
```

</details>

## Q10. ♻️ Refactor Duplicated Logic

Consider a program that repeats the same addition logic and output in several places. Explain how extracting a method improves maintainability. Then create a method that accepts two integers and returns their sum, and use it from at least three places.

<details>
<summary>Solution and reasoning</summary>

Extracting the repeated operation into a method creates one place to update and test the logic. Every call then uses the same implementation, reducing the chance that duplicated copies behave differently.

```java
static int sum(int a, int b) {
    return a + b;
}
```

Example calls:

```java
System.out.println(sum(2, 3));
System.out.println(sum(8, 9));
System.out.println(sum(100, -1));
```

</details>

## 💭 Reflection

After finishing, make sure you can explain:

- Why Java is pass-by-value even for arrays and objects.
- Why mutating an array differs from reassigning its parameter.
- How scope and shadowing affect variable access.
- How varargs and overloading differ.
- Why small methods improve reuse and testing.
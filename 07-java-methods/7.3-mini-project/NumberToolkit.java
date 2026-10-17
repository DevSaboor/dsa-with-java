import java.util.Scanner;

public class NumberToolkit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Number Toolkit ===");
            System.out.println("1. Check prime");
            System.out.println("2. Check three-digit Armstrong number");
            System.out.println("3. List three-digit Armstrong numbers");
            System.out.println("4. Sum integers");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a menu number.");
                input.next();
                System.out.print("Choose an option: ");
            }

            choice = input.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter an integer: ");

                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input. Enter an integer.");
                        input.next();
                        System.out.print("Enter an integer: ");
                    }

                    int number = input.nextInt();

                    if (isPrime(number)) {
                        System.out.println(number + " is prime.");
                    } else {
                        System.out.println(number + " is not prime.");
                    }
                    break;
                }

                case 2: {
                    System.out.print("Enter a three-digit integer: ");

                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input. Enter an integer.");
                        input.next();
                        System.out.print("Enter a three-digit integer: ");
                    }

                    int number = input.nextInt();

                    if (isArmstrong(number)) {
                        System.out.println(number + " is a three-digit Armstrong number.");
                    } else {
                        System.out.println(number + " is not a three-digit Armstrong number.");
                    }
                    break;
                }

                case 3:
                    System.out.println("Three-digit Armstrong numbers:");
                    for (int number = 100; number <= 999; number++) {
                        if (isArmstrong(number)) {
                            System.out.print(number + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 4: {
                    System.out.print("How many integers will you add? ");

                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input. Enter a non-negative count.");
                        input.next();
                        System.out.print("How many integers will you add? ");
                    }

                    int count = input.nextInt();

                    if (count < 0) {
                        System.out.println("Count cannot be negative.");
                        break;
                    }

                    int[] values = new int[count];

                    for (int i = 0; i < count; i++) {
                        System.out.print("Enter integer " + (i + 1) + ": ");

                        while (!input.hasNextInt()) {
                            System.out.println("Invalid input. Enter an integer.");
                            input.next();
                            System.out.print("Enter integer " + (i + 1) + ": ");
                        }

                        values[i] = input.nextInt();
                    }

                    System.out.println("Sum: " + sum(values));
                    break;
                }

                case 0:
                    System.out.println("Toolkit closed.");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 0);

        input.close();
    }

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

    static int sum(int a, int b) {
        return a + b;
    }

    static int sum(int... values) {
        int total = 0;

        for (int value : values) {
            total += value;
        }

        return total;
    }
}
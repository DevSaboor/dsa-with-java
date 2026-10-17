import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Console Calculator ===");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Remainder (%)");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a menu number.");
                input.next();
                System.out.print("Choose an option: ");
            }

            choice = input.nextInt();

            if (choice == 0) {
                System.out.println("Calculator closed.");
                continue;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid menu choice.");
                continue;
            }

            System.out.print("Enter first number: ");

            while (!input.hasNextDouble()) {
                System.out.println("Invalid input. Enter a number.");
                input.next();
                System.out.print("Enter first number: ");
            }

            double a = input.nextDouble();

            System.out.print("Enter second number: ");

            while (!input.hasNextDouble()) {
                System.out.println("Invalid input. Enter a number.");
                input.next();
                System.out.print("Enter second number: ");
            }

            double b = input.nextDouble();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + (a + b));
                    break;

                case 2:
                    System.out.println("Result: " + (a - b));
                    break;

                case 3:
                    System.out.println("Result: " + (a * b));
                    break;

                case 4:
                    if (b == 0.0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (a / b));
                    }
                    break;

                case 5:
                    if (b == 0.0) {
                        System.out.println("Cannot calculate remainder by zero.");
                    } else {
                        System.out.println("Result: " + (a % b));
                    }
                    break;

                default:
                    // The menu choice is validated before reaching this switch.
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 0);

        input.close();
    }
}
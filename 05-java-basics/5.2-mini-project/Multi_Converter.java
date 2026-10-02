import java.util.Scanner;

public class Multi_Converter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice = 0;

        while (choice != 3) {

            System.out.println("========================");
            System.out.println("     MULTI-CONVERTER");
            System.out.println("========================");
            System.out.println("1. Celsius -> Fahrenheit");
            System.out.println("2. USD -> PKR");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {

                System.out.print("Enter Celsius: ");
                double celsius = input.nextDouble();

                double fahrenheit = (celsius * 9 / 5) + 32;

                System.out.println("Fahrenheit: " + fahrenheit);
                System.out.println();

            } else if (choice == 2) {

                System.out.print("Enter USD: ");
                double usd = input.nextDouble();

                int rate = 280;
                double pkr = usd * rate;

                System.out.println("PKR: " + pkr);
                System.out.println();

            } else if (choice == 3) {

                System.out.println("Thank you for using Multi-Converter!");

            } else {

                System.out.println("Invalid choice.");
                System.out.println("Please select 1, 2, or 3.");
                System.out.println();
            }
        }

        input.close();
    }
}


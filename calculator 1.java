import java.util.*;

public class Calculator {

    // Method to perform calculation
    public static double calculate(double num1, double num2, char operator) {
        switch (operator) {
            case '+': return num1 + num2;
            case '-': return num1 - num2;
            case '*': return num1 * num2;
            case '/':
                if (num2 == 0) {
                    throw new ArithmeticException("Cannot divide by zero!");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Invalid operator!");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Java Calculator ===");

        while (running) {
            try {
                System.out.print("\nEnter expression (e.g., 5 + 3): ");
                String input = scanner.nextLine();

                // Split input into parts
                String[] parts = input.trim().split(" ");

                if (parts.length != 3) {
                    System.out.println("Invalid format! Use: number operator number");
                    continue;
                }

                double num1 = Double.parseDouble(parts[0]);
                char operator = parts[1].charAt(0);
                double num2 = Double.parseDouble(parts[2]);

                double result = calculate(num1, num2, operator);

                System.out.println("Result: " + result);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            // Continue or exit
            System.out.print("Do you want to continue? (yes/no): ");
            String choice = scanner.nextLine().toLowerCase();

            if (choice.equals("no")) {
                running = false;
            }
        }

        System.out.println("Calculator closed.");
        scanner.close();
    }
}
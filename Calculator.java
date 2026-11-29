import java.util.Scanner;

public class MultiFunctionCalculator {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== MULTI-FUNCTION CONSOLE CALCULATOR ===");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Modulus (%)");
            System.out.println("6. Power (x^y)");
            System.out.println("7. Square Root (√x)");
            System.out.println("8. Factorial (n!)");
            System.out.println("9. Exit");
            System.out.print("Choose an operation: ");

            int choice = scanner.nextInt();

            if (choice == 9) {
                System.out.println("Calculator closed.");
                break;
            }

            switch (choice) {
                case 1 -> binaryOp("add");
                case 2 -> binaryOp("sub");
                case 3 -> binaryOp("mul");
                case 4 -> binaryOp("div");
                case 5 -> binaryOp("mod");
                case 6 -> binaryOp("pow");
                case 7 -> handleSqrt();
                case 8 -> handleFactorial();
                default -> System.out.println("Invalid option! Select 1-9.");
            }
        }
    }

    private static void binaryOp(String op) {
        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        switch (op) {
            case "add" -> System.out.println("Result: " + (a + b));
            case "sub" -> System.out.println("Result: " + (a - b));
            case "mul" -> System.out.println("Result: " + (a * b));
            case "div" -> {
                if (b == 0) {
                    System.out.println("Error: Division by zero is undefined.");
                } else {
                    System.out.println("Result: " + (a / b));
                }
            }
            case "mod" -> {
                if (b == 0) {
                    System.out.println("Error: Modulus by zero is undefined.");
                } else {
                    System.out.println("Result: " + (a % b));
                }
            }
            case "pow" -> System.out.println("Result: " + Math.pow(a, b));
        }
    }

    private static void handleSqrt() {
        System.out.print("Enter a non-negative number: ");
        double num = scanner.nextDouble();
        if (num < 0) {
            System.out.println("Error: Cannot compute square root of a negative number.");
        } else {
            System.out.println("Result: " + Math.sqrt(num));
        }
    }

    private static void handleFactorial() {
        System.out.print("Enter a non-negative integer (0-20): ");
        int n = scanner.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Error: Enter an integer between 0 and 20.");
            return;
        }
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        System.out.println(n + "! = " + fact);
    }
}
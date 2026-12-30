import java.util.Scanner;

public class BasicCalculatorProgramm {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double result;
        char operator;
        boolean valid;
        String again;

        System.out.println("Welcome to the Terminal Calculator");

        do {
            result = 0;
            valid = true;

            System.out.print("Enter the first number: ");
            while (!scanner.hasNextDouble()) {
                scanner.next(); // throw away the bad input
                System.out.print("That's not a number. Try again: ");
            }
            a = scanner.nextDouble();

            System.out.print("Enter an operator (+ - * / %): ");
            operator = scanner.next().charAt(0);

            System.out.print("Enter the second number: ");
            while (!scanner.hasNextDouble()) {
                scanner.next();
                System.out.print("That's not a number. Try again: ");
            }
            b = scanner.nextDouble();

            switch (operator) {
                case '+' -> result = a + b;
                case '-' -> result = a - b;
                case '*' -> result = a * b;
                case '/' -> {
                    if (b == 0) {
                        System.out.println("You can't divide by zero.");
                        valid = false;
                    } else {
                        result = a / b;
                    }
                }
                case '%' -> {
                    if (b == 0) {
                        System.out.println("You can't divide by zero.");
                        valid = false;
                    } else {
                        result = a % b;
                    }
                }
                default -> {
                    System.out.println("That's not a valid operator.");
                    valid = false;
                }
            }

            if (valid) {
                System.out.println("Result: " + result);
            }

            System.out.print("Calculate again? (y/n): ");
            again = scanner.next();
        } while (again.equalsIgnoreCase("y"));

        System.out.println("Goodbye!");
        scanner.close();
    }
}

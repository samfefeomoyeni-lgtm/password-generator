package com.emma.passwordgenerator;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Welcome to the Password Generator ===");

        int length = getIntInput(scanner, "Enter desired password length (e.g., 12): ", 1, 128);
        
        boolean includeUppercase = getBooleanInput(scanner, "Include uppercase letters? (y/n): ");
        boolean includeLowercase = getBooleanInput(scanner, "Include lowercase letters? (y/n): ");
        boolean includeNumbers = getBooleanInput(scanner, "Include numbers? (y/n): ");
        boolean includeSymbols = getBooleanInput(scanner, "Include symbols? (y/n): ");

        try {
            GeneratorOptions options = new GeneratorOptions(length, includeUppercase, includeLowercase, includeNumbers, includeSymbols);
            PasswordGenerator generator = new PasswordGenerator();
            String password = generator.generate(options);

            System.out.println("\n--- Generated Password ---");
            System.out.println(password);
            System.out.println("--------------------------\n");

        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
            System.out.println("Please try again with valid options.\n");
        }
        
        scanner.close();
    }

    private static int getIntInput(Scanner scanner, String prompt, int min, int max) {
        int input = -1;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                if (input >= min && input <= max) {
                    scanner.nextLine(); // consume newline
                    break;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // consume invalid input
            }
        }
        return input;
    }

    private static boolean getBooleanInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
            }
        }
    }
}

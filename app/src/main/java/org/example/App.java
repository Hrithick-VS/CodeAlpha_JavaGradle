package org.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("===== JAVA CALCULATOR =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        double result;

        switch (choice) {
            case 1:
                result = calculator.add(a, b);
                break;

            case 2:
                result = calculator.subtract(a, b);
                break;

            case 3:
                result = calculator.multiply(a, b);
                break;

            case 4:
                result = calculator.divide(a, b);
                break;

            default:
                System.out.println("Invalid choice!");
                scanner.close();
                return;
        }

        System.out.println("Result: " + result);

        scanner.close();
    }
}
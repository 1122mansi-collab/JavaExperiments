package JavaExperiments;

import java.util.Scanner;

// Custom Exception
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}

public class ExceptionHandlingExample {

    // Using throws and throw
    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above!");
        } else {
            System.out.println("You are eligible.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Try, Catch and Finally
        try {

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            int result = 100 / num;

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");

        } finally {

            System.out.println("First operation completed.");
        }

        // Custom Exception
        try {

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            checkAge(age);

        } catch (InvalidAgeException e) {

            System.out.println("Exception: " + e.getMessage());

        } finally {

            System.out.println("Age checking completed.");
        }

        sc.close();
    }
}


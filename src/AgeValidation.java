//2. Create a custom runtime exception called InvalidAgeException.
//        • Throw this exception if age is less than 18 while creating a User object.
//        • Catch the exception and print a meaningful error message.
//        • Demonstrate why this exception is treated as a runtime exception.

import java.util.Scanner;

// Define the custom exception class
class InvalidAgeException extends RuntimeException {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class AgeValidation {
    static void checkAge(int age) {
        if (age < 18) {
            // Use 'throw new' and correct the string literal
            throw new InvalidAgeException("Invalid Age! You must be at least 18 years old.");
        } else {
            System.out.println("Valid age. You are eligible.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            checkAge(age);
        } catch (InvalidAgeException e) {
            // Correct the string concatenation
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            // Correct the string literal
            System.out.println("Age verification completed.");
            sc.close();
        }
    }
}

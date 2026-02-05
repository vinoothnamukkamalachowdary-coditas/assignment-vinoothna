//1. Write a Java program that:-
//        * Takes two integers from the user.
//        * Performs division of the first number by the second.
//        * Handles the following exceptions: -
//        o ArithmeticException (division by zero)
//        o InputMismatchException (non-integer input) -
//        o Uses multiple catch blocks and a finally block to print: “Program execution
//        completed.

import java.util.Scanner;
import java.util.InputMismatchException;

public class DivisionException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = a / b;   // may cause ArithmeticException
            System.out.println("Result = " + result);
        }

        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }

        catch (InputMismatchException e) {
            System.out.println("Error: Please enter only integers.");
        }

        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
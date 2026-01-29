import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Get the size of the butterfly pattern
        System.out.print("Enter the size of the butterfly pattern: ");
        int n = scanner.nextInt();

        // Step 2: Print the upper half of the butterfly pattern
        for (int i = 1; i <= n; i++) {
            // Step 3: Print the left wing of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Step 4: Print spaces in the middle
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Step 5: Print the right wing of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Step 6: Print the lower half of the butterfly pattern
        for (int i = n; i >= 1; i--) {
            // Step 7: Print the left wing of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Step 8: Print spaces in the middle
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Step 9: Print the right wing of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Close the scanner
        scanner.close();
    }
}
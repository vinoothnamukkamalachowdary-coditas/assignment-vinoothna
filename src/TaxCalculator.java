import java.util.Scanner;

class TaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Choose regime (1-Old, 2-New): ");
        int choice = sc.nextInt();

        double tax = 0;

        if (choice == 2) { // New regime
            if (salary > 1500000) tax = salary * 0.30;
            else if (salary > 1250000) tax = salary * 0.25;
            else if (salary > 1000000) tax = salary * 0.20;
            else if (salary > 750000) tax = salary * 0.15;
            else if (salary > 500000) tax = salary * 0.10;
            else if (salary > 250000) tax = salary * 0.05;
        } else { // Old regime
            if (salary > 1000000) tax = salary * 0.30;
            else if (salary > 500000) tax = salary * 0.20;
            else if (salary > 250000) tax = salary * 0.05;
        }

        System.out.println("Tax = " + tax);
    }
}
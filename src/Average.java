import java.util.Scanner;
class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1:");
        int num1 = sc.nextInt();
        System.out.println("Enter number 2:");
        int num2 = sc.nextInt();
        System.out.println("Enter number 3:");
        int num3 = sc.nextInt();
        int average = (num1 + num2 + num3) / 3;
        System.out.println("Average of three numbers is:" + average);
    }
 }
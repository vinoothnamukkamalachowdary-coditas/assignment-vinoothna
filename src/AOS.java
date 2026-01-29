//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutt
import java.util.Scanner;

class AOS {
    public static void main(String[] args) {
        //Taking input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of square:");
        int side = sc.nextInt();
        //Area Calculation
        int Area = side * side;
        //Printing Result
        System.out.println("The area of square is:" + Area);
    }
}
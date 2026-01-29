import java.io.*;
import java.util.*;

public class ShoppingApp {

    // Product class in same file
    static class Product {
        int id;
        String name;
        double price;
        double gst;
        int availableQuantity;

        Product(int id, String name, double price, double gst, int availableQuantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.gst = gst;
            this.availableQuantity = availableQuantity;
        }
    }

    public static void main(String[] args) throws Exception {

        Product[] products = new Product[10];
        int count = 0;

        // Read from file
        Scanner fileScanner = new Scanner(new File("src/products.txt"));
        while (fileScanner.hasNext()) {
            products[count++] = new Product(
                    fileScanner.nextInt(),
                    fileScanner.next(),
                    fileScanner.nextDouble(),
                    fileScanner.nextDouble(),
                    fileScanner.nextInt()
            );
        }

        Scanner sc = new Scanner(System.in);
        double total = 0;

        while (true) {
            System.out.println("\n1. Show Products");
            System.out.println("2. Buy Product");
            System.out.println("3. Checkout");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                for (int i = 0; i < count; i++) {
                    Product p = products[i];
                    System.out.println(p.id + " " + p.name +
                            " Price:" + p.price +
                            " GST:" + p.gst + "%" +
                            " Stock:" + p.availableQuantity);
                }
            }

            else if (choice == 2) {
                System.out.print("Enter product id: ");
                int id = sc.nextInt();

                for (int i = 0; i < count; i++) {
                    if (products[i].id == id) {
                        System.out.print("Enter quantity: ");
                        int q = sc.nextInt();

                        double price = products[i].price * q;
                        double gstAmount = price * products[i].gst / 100;
                        double finalPrice = price + gstAmount;

                        total += finalPrice;
                        products[i].availableQuantity -= q;

                        System.out.println("Added! Amount with GST: " + finalPrice);
                    }
                }
            }

            else if (choice == 3) {
                System.out.println("Total Amount to Pay: " + total);
                System.out.println("Thank you!");
                break;
            }
        }
    }
}
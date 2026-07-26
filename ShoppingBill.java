import java.util.Scanner;

public class ShoppingBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        double total = quantity * price;

        System.out.println("\n----- Shopping Bill -----");
        System.out.println("Quantity : " + quantity);
        System.out.println("Price    : " + price);
        System.out.println("Total    : " + total);

        sc.close();
    }
}
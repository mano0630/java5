import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Deposit Amount: ");
        double deposit = sc.nextDouble();

        double totalBalance = balance + deposit;

        System.out.println("\n----- Bank Details -----");
        System.out.println("Balance      : " + balance);
        System.out.println("Deposit      : " + deposit);
        System.out.println("Total Balance: " + totalBalance);

        sc.close();
    }
}
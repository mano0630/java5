import java.util.Scanner;

public class FoodMenu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Idli");
        System.out.println("2. Dosa");
        System.out.println("3. Pongal");
        System.out.println("4. Poori");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();

        switch(choice) {
            case 1:
                System.out.println("You Selected Idli");
                break;
            case 2:
                System.out.println("You Selected Dosa");
                break;
            case 3:
                System.out.println("You Selected Pongal");
                break;
            case 4:
                System.out.println("You Selected Poori");
                break;
            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
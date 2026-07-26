import java.util.Scanner;

public class Department {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Department Code: ");
        int code = sc.nextInt();

        switch(code) {
            case 101:
                System.out.println("Computer Science");
                break;
            case 102:
                System.out.println("Information Technology");
                break;
            case 103:
                System.out.println("Electronics");
                break;
            case 104:
                System.out.println("Mechanical");
                break;
            default:
                System.out.println("Invalid Department Code");
        }

        sc.close();
    }
}
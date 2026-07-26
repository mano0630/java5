import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String assignedPassword = "java123";

        System.out.print("Enter Password: ");
        String password = sc.next();

        if (password.equals(assignedPassword))
            System.out.println("Password Matched");
        else
            System.out.println("Invalid Password");

        sc.close();
    }
}
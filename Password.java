import java.util.Scanner;
public class Password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "mano30";
        String enteredPassword;
        do {
            System.out.print("Enter Password: ");
            enteredPassword = sc.nextLine();

            if (!enteredPassword.equals(correctPassword)) {
                System.out.println("Incorrect Password! Try Again.");
            }

        } while (!enteredPassword.equals(correctPassword));

        System.out.println("Password Verified Successfully!");
        sc.close();
    }
}
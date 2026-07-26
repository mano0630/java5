import java.util.Random;
import java.util.Scanner;

public class Game2 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int target = random.nextInt(100) + 1;
        int guess;

        do {
            System.out.print("Enter your guess (1-100): ");
            guess = sc.nextInt();

            if (guess < target) {
                System.out.println("Your guess is too low.");
            } else if (guess > target) {
                System.out.println("Your guess is too high.");
            } else {
                System.out.println("Congratulations! Your guess is correct.");
            }

        } while (guess != target);

        sc.close();
    }
}
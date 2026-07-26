import java.util.Scanner;

public class student {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your percentage: ");
        double percentage = sc.nextDouble();

        System.out.print("Enter your grade: ");
        char grade = sc.next().charAt(0);

        System.out.print("Is Passed (true/false): ");
        boolean isPassed = sc.nextBoolean();

        System.out.println("\n--- Student Details ---");
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Percentage : " + percentage);
        System.out.println("Grade : " + grade);
        System.out.println("Is Passed : " + isPassed);

        sc.close();
    }
}
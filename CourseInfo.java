import java.util.Scanner;

public class CourseInfo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Course ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Trainer Name: ");
        String trainer = sc.nextLine();

        System.out.print("Enter Course Duration (Months): ");
        int duration = sc.nextInt();

        System.out.println("\n===== COURSE DETAILS =====");
        System.out.println("Course ID      : " + id);
        System.out.println("Course Name    : " + name);
        System.out.println("Trainer Name   : " + trainer);
        System.out.println("Duration       : " + duration + " Months");
        System.out.println("Status         : Successfully Registered");

        sc.close();
    }
}
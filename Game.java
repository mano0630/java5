import java.util.Random;
import java.util.Scanner;
public class Game{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String[]choice={"rock","paper","scissors"};
        System.out.println("1-rock");
        System.out.println("2-papper");
        System.out.println("3-scissor");
        System.out.print("Enter your choice (1-3):");
        int userchoice=sc.nextInt();
        int computerchoice=random.nextInt(3)+1;
        System.out.println("your choice:"+choice[userchoice-1]);
        System.out.println("computer choice:"+choice[computerchoice-1]);
        if(userchoice==computerchoice){
            System.out.println("Match Draw:");
        }
        else if((userchoice==1 && computerchoice==3) ||
                (userchoice==2 && computerchoice==1) || 
                (userchoice==3 && computerchoice==2)){
                 System.out.println("you win :");
             }
        else {
            System.out.println("computer wins:");
        }
        sc.close();
    }
}
    
    


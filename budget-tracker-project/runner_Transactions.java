import java.util.Scanner;
import java.util.ArrayList;
public class runner_Transactions{
  public static void main(String[] args){ 
Scanner scan = new Scanner(System.in);
double userTotal = 0;

String choice = "";
       while(!choice.equals("n")) {
           System.out.print("Hello, do you want to add a new income or expense?(y/n): ");
           choice = scan.nextLine().trim().toLowerCase();

           if (choice.equals("y")) {
              System.out.println("Great! Would you like to add an income or expense?");
           } else if (!choice.equals("n")) {
               System.out.println("Invalid choice.");
           } else {
               System.out.println("Bye!");
           }


if(choice.equals("income")) {
  System.out.println("How much will be added to your account?(enter amount");


  }





}




  }
}
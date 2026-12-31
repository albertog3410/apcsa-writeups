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
            addTransactions(scan);
           } else if (!choice.equals("n")) {
               System.out.println("Invalid choice.");
           } else {
               System.out.println("Bye!");
           }
}




  }

             public static void addTransactions(Scanner scan) {
              System.out.println("Enter the number of incomes that you want to do:");
              double totalExp = 0;
              double totalInc = 0;
              int incLen = scan.nextInt();
              System.out.println("Enter the number of expenses that you want to do:");
              int expLen = scan.nextInt();
              // Incomes
              if(incLen >= 0) {
                  
                for(int i = 0; i < incLen; i++) {
                System.out.println("Please enter how much income will be added to your account?");
                  double income = scan.nextDouble();
                  totalInc += income;

                System.out.println("On what month did you recieve this income?");
                  String incMonth = scan.nextLine();

                }
              }
              // Expenses
              if(expLen >= 0) {

            for(int i = 0; i < expLen; i++) {
                System.out.println("Please enter how much does your account owe?");
                  double expenses = scan.nextDouble();
                  totalExp += expenses;
          }
              }
              
System.out.println(totalExp);
System.out.println(totalInc);

           }
           public static void viewTransactions() {

           }

}
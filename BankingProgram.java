import java.util.Scanner;

public class BankingProgram {
   static  Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // JAVA BANKING PROGRAM

        double balance = 0 ;
        boolean isRunning = true;
        int choice;

        while (isRunning) {

            System.out.println("********");
            System.out.println("BANKING PROGRAM");
            System.out.println("********");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit ");
            System.out.println("3. Withdraw ");
            System.out.println(" 4. Exit ");
            System.out.println("********");

            //GET AND PROCESS USER CHOICE
            System.out.print("Enter your choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }
        System.out.println("Thank you!");

        sc.close();
    }
     static void showBalance(double balance){
         System.out.printf("$%.2f\n", balance);

     }
     static double deposit(){

         System.out.print("Enter an amount :");
         double amount = sc.nextDouble();

         if(amount < 0 ){
             System.out.println("Amount can't be negative " );
             return 0 ;
         }else {
             return amount;
         }
     }
     static double withdraw(double balance){

         System.out.print("Enter amount to be withdrawn :  ");
         double amount = sc.nextDouble();

         if(amount > balance ){
             System.out.println("Insufficient Balance");
             return 0;
         }else if (amount < 0) {
             System.out.println("Amount can't be negative");
             return 0;
         }else {
             return amount;
         }


     }
}

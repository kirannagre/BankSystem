package bank;
import java.util.Scanner;
public class Main {
   public static void main(String[]args) {
Scanner sc = new Scanner(System.in);
Bank bank = new Bank();

while (true) {
	System.out.println("\n--- Bank Menu---");
	System.out.println("1. Create Account");
	System.out.println("2. Deposit");
	System.out.println("3. withdraw");
	System.out.println("4. display all Account");
	System.out.println("5. Exist");
	System.out.println(" Enter choice:");

	
	int choice = sc.nextInt();
	 switch (choice) {

     case 1:
         System.out.print("Enter Account No: ");
         long accNo = (long) sc.nextInt();
         sc.nextLine(); // consume leftover newline

         System.out.print("Enter Name: ");
         String name = sc.nextLine();

         System.out.print("Enter Balance: ");
         double bal = sc.nextDouble();

         // Create SavingsAccount object and add to Bank
         bank.createAccount(new SavingAccount(accNo, name, bal));
         break;

     case 2:
         System.out.print("Enter Account No: ");
         accNo = (long) sc.nextInt();

         Account acc = bank.findAccount(accNo);
         if (acc != null) {
             System.out.print("Enter Deposit Amount: ");
             acc.deposite(sc.nextDouble());
         } else {
             System.out.println("Account Not Found!");
         }
         break;

     case 3:
         System.out.print("Enter Account No: ");
         accNo = sc.nextInt();

         acc = bank.findAccount(accNo);
         if (acc != null) {
             System.out.print("Enter Withdraw Amount: ");
             acc.withdrawn(sc.nextDouble());
         } else {
             System.out.println("Account Not Found!");
         }
         break;

     case 4:
         bank.displayAllAccount(); // display all accounts
         break;

     case 5:
         System.out.println("Thank you for using Bank System!");
         System.exit(0); // exit program

     default:
         System.out.println("Invalid Choice! Try again.");
 }
}
}
}



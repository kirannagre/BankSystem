package bank;

import java.util.ArrayList;
public class Bank {
 private ArrayList<Account> accounts = new ArrayList <>();
 
 public void createAccount(Account acc) {
	 accounts.add(acc);
	 System.out.println("Account creted Successfully");
 }
 public Account findAccount(Long accNo) {
 for(Account acc : accounts) {
	 if(acc.getAccountNumber() == accNo) {
		 return acc;
	 }
 }
 return null;
 }
 public void displayAllAccount() {
	 if(accounts.isEmpty()) {
		 System.out.println("No accounts found");
	 }
	 for(Account acc : accounts) {
		 acc.display();
	 }
 }
 
}

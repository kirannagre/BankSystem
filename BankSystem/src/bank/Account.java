package bank;

public class Account {
  private long accountNumber;
  private  String name;
  protected double balance;
  public Account(Long accountNumber, String name, double balance) {
	super();
	this.accountNumber = (long) accountNumber;
	this.name = name;
	this.balance = balance;
  }
   public void deposite(double amount) {
	   balance +=amount;
	   System.out.println("Deposite:" +amount);
   }
   public void withdrawn(double amount) {
	   if(amount > balance) {
		   System.out.println("Insufficient Balancel");
	   }else {
		   balance -=amount;
		   System.out.println("withdraw:"+ amount);
	   }
   }
   public void display() {
	   System.out.println("Acc No:"+ accountNumber +
			   "|Name:" + name +
			   "|Balance:" + balance);
   }
   public long getAccountNumber() {
	return accountNumber;
   }
    
}

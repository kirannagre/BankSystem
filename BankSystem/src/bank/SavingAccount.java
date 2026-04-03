package bank;

public class SavingAccount extends Account {

	public SavingAccount(long accountNumber, String name, double balance) {
		super(accountNumber, name, balance);
	}

	public void addIntrest() {
		balance +=balance *0.05;
		System.out.println("Interest Added Current Balance:" + balance);
	}

}

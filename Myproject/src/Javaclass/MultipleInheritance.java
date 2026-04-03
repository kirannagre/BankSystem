package Javaclass;
/*
  When we inherit two or more interface in a single derived class is called multiple inheritance.
  Note: To inherit interface we use implements keyword.
 */

interface portfolio{
	void acccountinfo();
}


interface balanceAmount
{
	void bal();
}

class MyAccountStatement  implements portfolio,balanceAmount{

	@Override
	public void bal() {
		float balance=100000.78F;
	  System.out.println("Balance: "+balance);
	}

	@Override
	public void acccountinfo() {
		
		String name="Kiran", acno="2129093019";
		System.out.println("Account Holder: "+name+" Account Number: "+acno);
		
	}
	
}


public class MultipleInheritance {
  public static void main(String [] args ) {
	  MyAccountStatement st=new MyAccountStatement();
	  st.acccountinfo();
	  st.bal();
  }
}

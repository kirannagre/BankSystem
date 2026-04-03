package Javaclass;

/*
 Encapsulation:In this we hide internal sensitive information of class by  binding multiple data into a  single 
 unit using Data binding concept. How we internal sensitive information in java. It is done by using private
 access modifier . But we all know that private access modifier cannot be access outside of class so we use 
 public setter and getter method.
 
 public setter method:It is used to set values for private members .
 public getter method :It is used to retrieve information of given class members.
 
 */
class Myreport{
	private String bloodgroup;
	private int age;
	private String Disease;
	private String bloodtest_status;//private member
	private float ph;
	
	
	
	//public setter method for given data member
	public void setreportdetails(String x,int y,String z,String st,float f)
	{
		bloodgroup=x;
		age=y;
		Disease=z;
		bloodtest_status=st;	
		ph=f;
	}
	
	
	//To get String Data members
	String getStringData()
	{
         return "Blood Group: "+bloodgroup+"\nDisease: "+Disease+"\nBlood test Status: "+bloodtest_status;		
	}
	
	
	//It is used to return age data.
	int getAge()
	{
		return age;// return statement :It pass control to calling function
	}
	
	
	float phlevel() {
		return ph;
	}
	
	
}


public class MedicalReport {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Object of class Myreport
		Myreport re=new Myreport();
		
		
		//calling setter using object
		re.setreportdetails("AB+", 21, "Viral", "positive",7.78F);
		
		
		//calling getter using object
		System.out.println(re.getStringData());
        System.out.println("Age: "+re.getAge()+"\nPH Level: "+re.phlevel());
		

	}

}

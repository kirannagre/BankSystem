package Javaclass;


class myAdharcard{
	
	private String Fullname;
	private int age;
	private String Dateofbirth;
	private String Address;
	
	
	public void SetAdharcarddetails(String x,int y,String DOB,String ADD)
	
	{
	    Fullname=x;
	    age = y;
	    Dateofbirth=DOB;
	    Address=ADD;
	    
	}
	
	String getStringdata()
		
	{
	    return "Fullname: "+Fullname+ "Address:"+Address+ "Dateofbirth:"+Dateofbirth;
	             	

	}
	
	int getAge()
	{
		 return age;
	}
	
	
	
	
	
}
public class Adharcard{
	public static void main(String[] args) {
		 
		
		myAdharcard AD=new  myAdharcard();
		 AD.SetAdharcarddetails("Kiran Vishwanath Nagre", 22, "12.05.2004", "At Mohjabandi, Ta. Risod, Dist. Washim");
        System.out.println(AD.getStringdata());
        System.out.println("Age: "+AD.getAge());
		
	
		
	}
	
}



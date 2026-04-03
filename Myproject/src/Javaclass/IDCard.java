//package Javaclass;
//
//
//class MyIdintity{
//	
//	 int ID;
//	 String Name;
//	 int rollnum;
//	 int Age;
//	 String gender;
//	 String Address;
//	
//
//
//	 void setIdentityDetails(String name, String gender, String address, int ID, int rollnum, int age)
// 
//{
//	
//	this.Name =name;
//	this.gender=gender;
//	this.Address=address;
//    this.ID =ID;
//    this.Age=age;
//    this.rollnum=rollnum;
//   
//	
//	
//}
//String getStringdata() {
//	return "Name: "+Name+ "\n Gender:" +gender+ "\nAddress:" + Address;
//}
//
//  String  getintdata(){
//    	return "ID: "+ID+ "rollnum:" +rollnum;
//    	 
//    }
//
//
//public class IDCard{
//
//	public static void main(String[] args) 
//	{
//		 MyIdintity Idientity =new MyIdintity();
//
//		Idientity.setIdentityDetails("Adinath", "male", "AT mohjabandi", 2025, 25, 22);
//
//		
//		//calling getter using object
//		System.out.println(Idientity.getStringdata());
//        System.out.println(Idientity.getintdata());
//	}
//	}
//
//}

package Javaclass;

//Corrected class name
class MyIdentity {

 int ID;
 String Name;
 int rollnum;
 int Age;
 String gender;
 String Address;

 // Corrected parameter usage
 void setIdentityDetails(String name, String gender, String address, int ID, int rollnum, int age) {
     this.Name = name;
     this.gender = gender;
     this.Address = address;
     this.ID = ID;
     this.rollnum = rollnum;
     this.Age = age;
 }

 String getStringData() {
     return "Name: " + Name + "\nGender: " + gender + "\nAddress: " + Address;
 }

 String getIntData() {
     return "ID: " + ID + "\nRoll Number: " + rollnum + "\nAge: " + Age;
 }
}

//Moved to separate class, correctly named
public class IDCard {
 public static void main(String[] args) {

     // Corrected spelling
     MyIdentity identity = new MyIdentity();

     identity.setIdentityDetails("Adinath", "male", "AT mohjabandi", 2025, 25, 22);

     // Calling getter methods
     System.out.println(identity.getStringData());
     System.out.println(identity.getIntData());
 }
}

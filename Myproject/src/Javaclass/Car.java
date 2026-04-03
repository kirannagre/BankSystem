package Javaclass;
import java.util.Scanner;
/*
Method: When we define a function inside a class is called method.
 
class:It is a prototype blueprint of given data which is used to store data member and behavior(functionality)
 It is declared by using class keyword in object oriented programming language.
 
Object :It is used to show information of given class member which we call inside a main class which we create 
using Java file.
 */

class CarFeatures{//class 
	
	//Type 1
	void throtle()//a method with no return value and no parameter
	{
		System.out.println("Car is moving with top speed");
	}
	

	//Type 2
	void maxspeed(int speed)// a method with no return value and with parameter
	{
          System.out.println("Max speed is "+speed);		
	}
	
	
	//A method with parameter and no return value(void ).
	void features(String A,String G,String B) {
		System.out.println("Driving Car using "+A+" "+G+" "+B);
	}
	
	
	
	//Type 3
	
	//A method with return value(String) and no parameter
	String Regisetered() {
		return "Niyaz";
	}
	
	int Otp()
	{
		return 101;
	}
	

	String name;
	String color;//data member
	
	
	//Type 4
	//A method with return value and with parameter (both)
	String BankDetails(String name ,String acno) {
		return "Account Holder name: "+name+" Accoutn Number: "+acno;
	}
	
}


//main class
public class Car {

	public static void main(String[] args) {
		
		//created object of features class using new keyword to create instance for different objects.
		CarFeatures c=new CarFeatures();
		
		
		//calling methods using object
		c.throtle();
		c.maxspeed(200);
		
		c.name="Audi";c.color="black";
		System.out.println(c.name+" "+c.color);//calling data members using object 
		
		c.features("Accelerator", "Gear", "Break");
		
		System.out.println("Registered Person is "+c.Regisetered());//method called using object
		
		System.out.println("Bank Detials: "+c.BankDetails("Niyaz", "12345678901"));
		
		System.out.println(c.Otp());
	}

}

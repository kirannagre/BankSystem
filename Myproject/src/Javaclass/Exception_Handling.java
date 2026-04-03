package Javaclass;

import java.io.*;
import java.lang.*;
/*
 
 In java Exception Handling is used to manage or handle runtime error in java .
 Runtime errors are generally used to handle logical based error in java.
 In java try , catch and throw keyword is used to handle runtime error .
 
 
 In java Exception is an inbuild class which is created and call from java.lang package
 
 try}
       //It will execute when there is no error
 |catch{
 |
       //If error will occur     
      //If try will not generated expected logic then it will pass an exception, 
 */

public class Exception_Handling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int a=34;
		 int b=2;
		 System.out.println(a/b);
	
		 
		 int d=24;
		 try {

			 int c=0;
			 System.out.println(d/c);
		 }catch(Exception e) {
			 System.out.println("Cannot divide by zero to given numbers");
		 }
		 
		 
		 //NullPointerException
		 String name="Kiran";
		 System.out.println(name);
		 System.out.println(name.length());
		 
		 
		 
		 
		 //with error
		
		 try {
			 String n=null;
			 System.out.println(n);
			 System.out.println(n.length());
			 	 
		 }
		 catch(Exception e) {
			 System.out.println("Null PointerException");
		 }
		 
		 
		 //ArrayOutOfBoundsException-When array index goes out ou bounds
		 
				 
	}
}

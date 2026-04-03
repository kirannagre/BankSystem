package Javaclass;
/*
 Abstraction:It is use to hide internal functionality of given class  using abstract class or interface.
 Abstraction is a mechanism which help to hide actual implementation or functionality of given code.
 
 
 abstract class:When we define a class with abstract keyword is called abstract class and every abstract
 class have atleast one abstract method.  In this we extends its properties into another class using 
 extends because it is a class and we implement its features using method overriding.
 
 
 example: 
           
           abstract  class classname{
               abstract returntype methodname();//same method
           }
           
           
           class2 extends classname{
               returntype methodname()//method
               {
                 //implementation
               }
           }
           
 
 */


//abtract class
abstract class Person{
	
	//abstract method with parameter
	abstract void info(String name,int id);
}


//Inheriting abstract class into another class
class DetailedInfo extends Person{

	
	//method overriding
	@Override
	void info(String name,int id) {
		System.out.println(name+" "+id);
	}
	
}

public class AbtractionExample {
   public static void main(String [] args) {
	   
	   
	  //object of parent class 
	  DetailedInfo de=new DetailedInfo();
	  de.info("Kiran", 10);
   }
}

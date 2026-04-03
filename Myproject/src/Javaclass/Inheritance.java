package Javaclass;
/*
    Inheritance is used to inherit or transfer data of parent class into child class.
    It provide data reusability (In java we can Inherit two things class and another interface)
    
    class inherit->extends 
    interface inherit ->implements
    
    Types of inheritance in java:
    1)Single :In this we inherit a base or parent into single child or derived class.
    2)Multilevel
    3)Hierarchical
    
 Note:In java to perform Multiple & Hybrid we use interface and it will be a part of abstraction in java not 
 basic inheritance.   
 
 
 //C++
 
 class A{
     //define
 }
 
 class B:public A{
    // properties of A inside B
 }
 
 
 Java 
 
 class A{
    //define
 }
 
 class B extends A{
    //we are inheriting or extending properties of A into B.
 }
 
 
 //Abstraction in C++
 class A{
     abstract void add()=0;
 }
 
 
(UPI Transaction) ->ATM CARD(Insert)->Authentication(pin)->Success->Interface
 
 class B:public A{
     //define that block inside this 
     void add()
     {
        //implementation(interface)
     }
 }
 
 
 //Abstraction in java
interface Transmission{
    void transmit();
}

class MessageParser implements Transmission{
         void transmit()
         {
               //implementation     
         }
}
 
 
 */

class FirstYear{
	public void eng1()
	{
		System.out.println("SEM-1 :[m-1,chemistry,physics,enginerring mechanics,engineering drawing]");

		System.out.println("SEM-2 :[m-2,chemistry,physics,Electrical,grammer]");
	}
}

class SecondYear extends  FirstYear{
	public void eng2()
	{
		System.out.println("SEM-3 :[All computing subjects,M-3]");

		System.out.println("SEM-4 :[All sem 4  subject]");
	}
}


//Multi-level Inheritance
class RouterConnection{
	void stage1()
	{
		System.out.println("Contact or Connect with Service provider");
	}
}

class BookConnection extends RouterConnection{
	void stage2()
	{

		System.out.println("Installation Slot Book");
	}
}


class  payment extends BookConnection{
	void stage3()
	{

		System.out.println("Payment For Connection");
	}
}




class Installation extends payment {
	void stage4()
	{

		System.out.println("Installation Done  Successfully ");
	}
}



public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       SecondYear sc=new SecondYear();
       sc.eng1();
       sc.eng2();
       
       
       Installation i=new Installation();
       i.stage1();
       i.stage2();
       i.stage3();
       i.stage4();
	}

}

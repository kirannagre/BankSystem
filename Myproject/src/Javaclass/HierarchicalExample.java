package Javaclass;

/*
 Hierarchical Inheritance:In this we inherit a single base class into multiple classes.
 
 
 
 */

class Father{
	void property1()
	{
		System.out.println("Child 1: "+"Home");
	}
	
	void property2()
	{
		System.out.println("Child 2: "+"farm");
	}
}
class Child1 extends Father{
	void get1()
	{
		property1();
	}
}

class Child2 extends Father{
	void get2()
	{
		property2();
	}
}

public class HierarchicalExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Child1 ch=new Child1();
		Child2 ch2=new Child2();
		
		ch.get1();
		ch2.get2();
	}

}

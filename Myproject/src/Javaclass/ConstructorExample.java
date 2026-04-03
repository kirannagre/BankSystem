package Javaclass;

/*
 Constructor :A constructor is an instance of class which call automatically  whenever 
 object of class will be created. 
 
 Note: In java class name and constructor will look same because it is an instance of class.
 
A constructor is characterized into two types:


1)Default Constructor:A constructor with no argument is called Default Constructor.In this we cannot 
                       change information .
 
 
2)Parameterized Constructor : A constructor with parameter is called parameterized constructor.
In this we can change information using parameter.


//Naming collision :When we use same parameter in class and constructor so it will create naming collision.

 */

class Course{
	
	//default
	public Course()
	{
		//block
		String name="AI/ML";
		System.out.println("Course: "+name);
	}
}

class Feedback{
	public Feedback(String review) {
		System.out.println("Review or Rating: "+review);
	}
}

//Naming Collision
/*
 this keyword:It is also an instance of class which help to refer object . Means you can say that it is us for object
 reference in java  (methods ,data members, constructor)
 */
class Myrepo{
	String repository;
	String name;
	String description;//members
	
	public Myrepo(String repository,String name,String description)
	{
		this.repository=repository;
		this.name=name;
		this.description=description;//data store
	}
	
	void display()
	{
		System.out.println(repository+" "+name+" "+description);
	}
	
}


public class ConstructorExample {
   public static void main(String [] args) {
	   Course c=new Course();
	   Course c2=new Course();
	   
	   
	   Feedback f=new Feedback("Average");
	   Feedback f2=new Feedback("ok ok");
	   Feedback f3=new Feedback("Need Improvement");
			   
	   Myrepo re=new Myrepo("HMS","master","Spring boot");
	   re.display();
   }
}

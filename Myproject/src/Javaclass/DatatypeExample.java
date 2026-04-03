package Javaclass;
import java.text.*;

class ProjectDetails{
	
	//data members
	
	String name="Skyguard";//string
	String tech[]= {"Python","IOT","YOLO","Hardware"};//array string
	int budget=35000;
	float height=15.89F;
	char grade='A';
	boolean working=true;
	
}













public class DatatypeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ProjectDetails p=new ProjectDetails();
		
		
		System.out.println("Name: "+p.name);
		
		System.out.println("Tech used :");
		for(int i=0;i<p.tech.length;i++)
		{
			System.out.println(p.tech[i]);
		}
		
		
		System.out.println("Budget: "+p.budget+"\nHeight: "+p.height);
		System.out.println("Grade Scored : "+p.grade+"\nWOrking Condition: "+p.working);
		
	}

}

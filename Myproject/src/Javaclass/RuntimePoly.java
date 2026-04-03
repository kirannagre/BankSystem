package Javaclass;




class Developer1{
	void software()
	{
		System.out.println("Java Developer");
	}
}

class Developer2 extends Developer1{
	public void software()
	{
		System.out.println("Mern Developer");
	}
}

class Developer3 extends Developer2{
	public void software()
	{
		System.out.println("Python developer");
	}
}

public class RuntimePoly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Developer3 obj=new Developer3();
		obj.software();
		
		Developer2 obj2=new Developer2();
		obj2.software();
		
		Developer1 obj3=new Developer1();
		obj3.software();
		

	}

}


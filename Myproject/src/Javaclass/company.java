package Javaclass;

class Employe{
	
	void fresher() {
	System.out.println("smart work");
}
	
	void DEP() {
		System.out.println("Departement method is generated");
	}


}



public class company {
	
	public static void main(String[]args) {
		Employe e=new Employe();
		e.DEP();
		e.fresher();
	}
}



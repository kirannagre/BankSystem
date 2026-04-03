package Javaclass;


abstract class  Employee{
	abstract void emp();
}

//single inheritance
class  EmployeeList extends Employee{

	@Override
	void emp() {
		String  name []= {"Niyaz","Hariom","Kiran"};
		for(int i=0;i<name.length;i++)
		{
			System.out.println(name[i]);
		}
		
	}
	
}


interface Interns{
	void techforintern();
	
}



//Multiple inheritance
class Company extends EmployeeList implements Interns{

	@Override
	public void techforintern() {
		String technology[]= {"Java","Web devlopment","SQL"};
		for(int j=0;j<technology.length;j++)
		{
			System.out.println(technology[j]);
		}
	}
	
}






public class HybridInheritance {
  public static void main(String [] args)
  {
	    Company c=new Company();
	    c.emp();
	    c.techforintern();
  }
}

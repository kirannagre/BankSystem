    package Javaclass;

    public class Employe {// class

	              int  id;
	              String name;
	              int rollno;
	              double salary;

    Employe(int id,String name ,int rollno, double salary){// constructor
                    	
                 this.id=id;
                 this.name=name;
                 this.rollno=rollno;
              	 this.salary=salary;
                    }
    
             void display() { //method
               System.out.println("Employe id:"+ id);
           	   System.out.println("Employe name:"+ name);
               System.out.println("Employe rollno:"+ rollno);
               System.out.println("Employe salary:"+ salary);
               System.out.println("===================================");   		
                    		
                    		
         	}
    
    public static void main(String[]args) {
                  
    	Employe emp1=new Employe(1 , "Adinath", 111, 50000);
    	Employe emp2=new Employe(2 , "Akash", 112, 25000);
    	Employe emp3=new Employe(3 , "Ankush", 113, 30000);
    	Employe emp4=new Employe(4 , "Adi", 114, 40000);
    	Employe emp5=new Employe(5 , "Adity", 1115, 20000);
    	
    	System.out.println("display employe detail");
    	emp1.display();emp2.display();emp3.display();emp4.display();
    	emp5.display();
    }
    }
    
	
	
	





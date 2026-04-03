package Javaclass;

 class level0  {
 
	void m1() {
		System.out.println("good evening");
	}
	
	 
}

 class level1 extends level0{
	   void m2() {
		   System.out.println("good night");
	   }
	
}
 
 class level2 extends level1{
	 void m3() {
		 System.out.println("good morning");
	 }
 }
 class completed extends level2{
	 void m4() {
	 System.out.println("succesfully");
 }
 
 }
 
 public class multilevel {
	 public static void main(String[] args) {
		completed c= new completed();
		c.m1();
		c.m2();
		c.m3();
		c.m4();
		 
	}
 }
	 
 
 
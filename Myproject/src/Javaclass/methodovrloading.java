package Javaclass;

public class methodovrloading {

	void krishna(String a) {
		System.out.println("welcome");

	}
	
	void krishna(int a, String b) {
		System.out.println("good morning");
	}
	void krishna(int a,int b) { 
		System.out.println("good night");
	}
	
		public static void main(String[] args) {
			methodovrloading k =new methodovrloading() ;								

			k.krishna(25,20);
			
		}
	}




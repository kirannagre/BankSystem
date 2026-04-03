package Javaclass;

import java.io.FileInputStream;

public class practicefilehandling {

	
	public static void main(String[]args) {
		
		
		try {
			
			FileInputStream fin= new FileInputStream("E://kiran.txt");
			int i=0;
			for (int j= fin.read();i != -1;) {
                System.out.print((char) i);
            }

			fin.close();
			
			
			
		}catch(Exception e ) {
			System.out.println(e);
		}
	}

}
		
		
		
		
	




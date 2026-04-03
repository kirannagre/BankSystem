package Project;

public class PatternHollowRectangle {
	public static void main(String[]args) {
		int a=10;
        int k=10;
        
        for(int i=1; i<=a; i++) {
         for(int j=1; j<=k; j++) {
        	if(i==1|| j==1|| i==k||j==a) {
        		System.out.print("*");
        		
        	}else {
        		System.out.print(" ");
        		
        	} 
         }
             System.out.println();
        }      
	}      
}

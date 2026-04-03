package Javaclass;

class BUSmodule{
	void work() {
	System.out.println("Bus module is working top");
    }

    void minspeed(int speed) {
    	 System.out.println("min speed is" +speed);
    }
    
}

    
    
    



public class Bus {
	

     public static void main(String []args) {
    	 BUSmodule  B= new BUSmodule();
    	 
    	B.minspeed(40);
    	B.work();
    	
     }	
    }

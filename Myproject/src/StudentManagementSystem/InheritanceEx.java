package StudentManagementSystem;

     class Motar{
	protected String brand;
	protected int speed;
	
	Motar(String brand , int speed ){
		
		this.brand=brand;
		this.speed=speed;
	}
	 public void displayinfo() {
		  System.out.println("brand:"+brand);
		  System.out.println("speed:"+speed);
	 }	  
	 }
	 
	 class Car extends Motar{
		   String  part;
		   Car(String brand ,int speed , String part){
			  super(brand , speed);
			   this.part=part;
		   }
	 public void displayinfo() {
		super.displayinfo();
		System.out.println("part:"+part);
	}
		   
		   
	 }

	
		 class Bicycle extends Car {
			    String name;

			    Bicycle(String brand, int speed, String name) {
			        super(brand, speed, name);
			        this.name = name;
			    }
			 
		 
		 
		 public void displayinfo() {
			 super.displayinfo();
			 System.out.println("name:"+name);
			 
		 }
	 }
	 class InheritanceEx{
	public static void main(String[] args) {
	
		Car c =new Car("scarpio",90 ,"engine");
		Bicycle b =new Bicycle("renger", 40 ,"cycle");
		
		System.out.println("car details");
		c.displayinfo();
		
		System.out.println("\nbicycle details");
		b.displayinfo();
	}
	

}


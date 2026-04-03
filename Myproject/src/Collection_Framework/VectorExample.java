package Collection_Framework;

import java.util.Iterator;
import java.util.Vector;

public class VectorExample {
	public static void main(String[] args) {
		
	
   Vector <Integer> v=new Vector<Integer>();
   
 v.add(100);
 v.add(200);
 v.add(300);
 v.add(400);
 v.add(500);
   
    System.out.println(v.remove(2));
    System.out.println(v);
}
}

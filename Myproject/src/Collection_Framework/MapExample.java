package Collection_Framework;

/*
 Map is not a normal collection framework  because 
 it not store only single data . It store data 
 in key-value pair format.
 
 Class HashMap<K,V>
 */
import java.util.*;
public class MapExample {
  public static void main(String [] args) {
	  Map<String , Integer> h1=new LinkedHashMap<>();
	  
	  h1.put("Hariom",100 );
	  h1.put("Kiran",70);
	  h1.put("Niyaz",80);
	  
	  System.out.println(h1);
	  
	  System.out.println(h1.get("Kiran"));
	  
	  System.out.println(h1.values());
	  
	  System.out.println(h1.keySet());
	  
	  
	  
	  
  }
}

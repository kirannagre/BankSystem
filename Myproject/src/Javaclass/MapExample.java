package collection;


/*
 Map interface maps unique keys to values .A key is an object that you use to retreive a value at a 
 later date.
 
 Types of map:
 1)HashMap
 2)EnumMap
 3)LinkedHashMap
 4)WeakHashMap
 5)TreeMap
 */
import java.util.*;

//created class
public class MapExample {
	
	  //data member
	  int id;
	  
	  
	  
	  //Parameterized constructor create
	  MapExample(int id){
		this.id=id;//refering id using this keyword  
		
	  }
	  
	  
	  
//We created methods 	  
	  public boolean equals(Object o) {
		  return o instanceof MapExample &&((MapExample) o).id==id;
	  }
	  
	  
	//if id ==id in proper format so it will print otherwise it goto next method to convert into +
	  // integer using hashcode.
	  
	  public int hashCode()
	  {
		return  Integer.hashCode(id);  //conversion
	  }
	  
	  
	  //converted Hascode integer into string
	  public String toString() {
		  return ""+id;
	  }
	
  public  static void main(String []args) {
	  
	  
	  //created multple instances of Map class (object)
	  
	  
	  Map<MapExample,String>name=new HashMap<>();
	 // Map<MapExample,String>name2=new HashMap<>();//[password:string]->Hascode->String
	  
	  
	  name.put(new MapExample(101),"Niyaz");
	  name.put(new MapExample(102),"Kiran");
	  name.put(new MapExample(103),"Hariom");

	  //check boolean method output that object is comparing hashkey data with actual id so
	  //answer will be false
	  MapExample m=new MapExample(101);
	  System.out.println(m.equals(101));
	 
	  
	  //Extra method to add default value for key
	  name.computeIfAbsent(new MapExample(104),k->"NewUser");
		 
	  System.out.println(name);
  }
}

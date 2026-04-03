package Collection_Framework;

/*
  List :It is a collection framework interface which can handle collection 
  with duplicate entities also and different entities.
  
  It can be handled and used by Arraylist and LinkedList in java generally 
 
 Note :It works on vector and  stack order instead of other properties.
 
Means Arraylist also start indexing from 0 to n-1 like original array. 
 */
import java.util.List;
import java.util.ArrayList;
public class Collection_Framework {
   public static void main(String [] args) {
	  List <Integer> l1=new ArrayList<Integer>();//products (quantity)->class Integer
	  List <String> l2=new ArrayList<String>();//products(name ,desciption)->Strng class
	  List <Float> l3=new ArrayList<Float>();//products(price)
	  List <Boolean> l4=new ArrayList<Boolean>();//product is available or not.
	  
	  
	  //adding elements in list 
	  l1.add(23);//append(to add element in end or last)
	  l1.add(45);
	  l1.add(67);
	  l1.add(67);
	  System.out.println(l1);
	  
	  
//	  index of element
	  
	  System.out.println(l1.indexOf(45));
	  	  
	  
	  
	  //insertion of element in a specific place
	  l1.add(2,52);
	  System.out.println("Value inserted:" +l1);
	  
	  
	  System.out.println(l1.lastIndexOf(67));
	  
	  //Calling output using format specifier
	  System.out.printf("Inde  x of element: %d\n", l1.indexOf(67));
	  
	  //String List
	  
	  l2.add("Kiran");
	  l2.add("Hariom");
	  l2.add("Niyaz");
	  
	  System.out.println(l2);
	  System.out.println(l2);
	  
//	  l2.clear();
//	  System.out.println(l2);
//	  
	  
	  
   }
}











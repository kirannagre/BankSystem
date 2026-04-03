package Collection_Framework;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {
  public static void main(String[] args) {
	  HashSet has=new HashSet();
 
	  has.add(10);
	  has.add(25.25f);
	  has.add(20);
	  has.add("kiran");
	  has.add(12.5f);
	  has.add('k');
	  has.add(null);
	  has.add('k');
	  has.add(null);
	  has.add("karan");
	  
	  Iterator i=has.iterator();
	  while(i.hasNext()) {
	  System.out.println(i.next());
}
	  System.out.println(has);
  }
}
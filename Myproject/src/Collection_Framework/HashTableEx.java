package Collection_Framework;

import java.util.Hashtable;

public class HashTableEx {
  public static void main(String[] args) {
	Hashtable<Integer, String> has=new Hashtable<Integer, String>();
	
	
	has.put(25, "arjun");
	has.put(50, "karan");
	has.put(25, "ram");
	has.put(22, "joker");
	
	System.out.println(has);
}
}

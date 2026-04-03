package Collection_Framework;

import java.util.TreeMap;

public class TreeMapEx {

	public static void main(String[] args) {
		TreeMap<Integer, String> map =new TreeMap<Integer, String>();
		
		map.put(125, "kiran");
		map.put(126, "kisan");
		map.put(124, "kiyan");
		map.put(123, "ran");
		map.put(122, "kir");
		
		System.out.println(map.replace(125, "krishna"));
		System.out.println(map);
	}
	
}

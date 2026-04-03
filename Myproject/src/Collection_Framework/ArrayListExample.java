package Collection_Framework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListExample {
	public static void main(String[] args) {
		
		
		ArrayList<User> users=new ArrayList<User>();
		
		User user1=new User(125, "kiran", "2025", "kiran@25gmail.com");
		User user2=new User(122, "ram", "2022", "ram@25gmail.com");
		User user3=new User(123, "sham", "2023", "sham@25gmail.com");
		User user4=new User(125, "hariom", "2024", "hariom@25gmail.com");

		users.add(user1);
		users.add(user2);
		users.add(user3);
		users.add(user4);
		
//		ListIterator<User> listIterator = users.listIterator();
//		
//		while(listIterator.hasNext());
//		{
//			System.out.println(listIterator.next()); 
//		}
		
//		
		
		
//		
//		Iterator<User> iterator = users.iterator(); 
//  while (iterator.hasNext())
//  {
//	  System.out.println(iterator.next());
//  }
		
		for (int i = 0; i < users.size(); i++) {
			
		
		System.out.println("ID 🥰🥰:"+users.get(i).getId());
		System.out.println("Username :"+users.get(i).getUsername());
		System.out.println("password:"+users.get(i).getPassword());
		System.out.println("Email:"+users.get(i).getEmail());				
		System.out.println("==============================");		
		}
		
		
		
		
//		for (User user : users) {
//			System.out.println(user);
//		}
//		
//		
		
		
//		Numbers.add(11);
//		Numbers.add(200);
//		Numbers.add(333);
//		Numbers.add(400);
//		for (Integer x : Numbers) {
//			if(x%2==0) {
//			System.out.println(x);
//		}
//		}
//		for (int i = 0; i<4; i++) {
//			System.out.println(Numbers.get(i));
//			System.out.println(i);
//		}
//		
//			
//		}
//		
//			
//		
//		
//	
//
	}
}

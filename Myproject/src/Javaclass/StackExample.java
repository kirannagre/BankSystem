package collection;
/*
 Stack is used to store data in LIFO order.
 */


import java.util.*;
public class StackExample {
 public static void main(String []args) {
	Stack<Float>obj=new Stack<>();
	
	obj.add(45.09F);
	obj.add(67.56F);
	obj.add(100.0F);
	
	//push
	obj.push(89.9F);
	obj.push(75.23F);
	obj.push(75.12F);
	
	LinkedList<Float>newobj=new LinkedList<>();
	newobj.push(25.09F);
	newobj.push(11.00F);newobj.push(11.38F);
	
	System.out.println(newobj);
	
	System.out.println(obj);
	System.out.println(obj.getFirst());
	obj.addAll(newobj);
	System.out.println(obj);
	
	
	System.out.println(obj.lastIndexOf(75.12F));
	
	
	//pop it remove last index of element in our object
	obj.pop();
	System.out.println(obj);
	
	//Indexing (0)
	obj.addFirst(10.0F);
	System.out.println(obj);
	
	//When we want to insert element in specific index.
	obj.add(3, 70.0F);
	System.out.println(obj);
	
	//
	obj.addLast(100.00F);
	System.out.println(obj);
	
	System.out.println(obj.search(75.12F));
	

	
	//In Everry Collection Framework class we need collections class to sort element in ascending order.
	//Ascending 
	Collections.sort(obj);
	
	//reverse to get descending order
	Collections.reverse(obj);
	
	
	System.out.println(obj);
	
	
 }
}

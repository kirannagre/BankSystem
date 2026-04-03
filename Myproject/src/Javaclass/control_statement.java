 package Javaclass;
import java.util.*;

/* 
 control statement: it is used to print a statement according specific condition or choice.
 1) if statement (it print only true statement)
 2) else statement(it print only false statement)
 3) else if/ladder if else (it work on multiple condition)
 above statement works on conditions.
 
 switch : when we select single statement from given multiple statement.
 in this user get opportunity to choose which statement user want to print.
 
 
 
 */

public class control_statement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a=45, b=45;
		if(a<b) {
			System.out.print("hello");
		}
		System.out.print("wrold");
		
		System.out.println("--------------------------");
		
		int n=sc.nextInt();
		if(n<50 &&n>100) {
			System.out.print( "nice guess");
			
		}
		else {
			System.out.print("oops your guess is wrong");
		}
	}
}	


	



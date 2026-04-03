package Javaclass;

import java.util.Scanner;

/*
 while
 do while
 for 
 nested for
 
 
 statements inside loops
 break
 continue
 goto(jumping loop)
 
 
 */
public class LoopExample {

	public static void main(String[] args) {
		
		//while
		Scanner sc=new Scanner(System.in);
		//int n=sc.nextInt();
		int i=1;//Initialization
		while(i<=10)//condition
		{
			System.out.println(i);
			i+=1;
		}

	}

}

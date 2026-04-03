
package Javaclass;

import java.util.Scanner;


public class AgeDifferenceCalculate {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("enter parent's school graduation year:");
		int parentyear = scanner.nextInt();
		
		System.out.print("enter child's school graduation year:");
		int childyear = scanner.nextInt();
		
		int agedifference = childyear- parentyear;
		
		System.out.println("Estimated age difference between parent and child: " + agedifference + " years");
		
	}
}


package Javaclass;

import java.util.Scanner;

public class ElseifExample {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="https://www.facebook.com";
		
		System.out.println("Try to login in Website");
		
		if(url=="https://www.google.com") {
			System.out.println("Webpage of Google will get open");
		}
		else if(url=="https://www.facebook.com") {
			System.out.println("Facebook Page will open");
		}
		else {
			System.out.println("Invalid URL");
		}
		
		
		Scanner sc=new Scanner(System.in);
		
		int marks=sc.nextInt();
		
		
		if(marks>80 && marks<=100) {
			System.out.println("Grade A");
		}
		if(marks>70 && marks<=80) {
			System.out.println("Grade B");
		}
		if(marks>50 && marks<=70) {
			System.out.println("Grade C");
		}
		
		

	}

}

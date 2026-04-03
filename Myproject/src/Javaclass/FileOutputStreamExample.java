package Javaclass;


import java.io.*;
public class FileOutputStreamExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		try {

			FileOutputStream fout=new FileOutputStream("E://mycode.txt");
			String data="Python programming";
			byte b[]=data.getBytes();
			fout.write(b);
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}

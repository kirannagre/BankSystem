package Javaclass;
/*
  In java to perform file handling we use java.io package which is mainly used to pass information into
  file and retreive information from file.
  
  In  java all data store in java.io is in stream.
 
  1)Stream:It is a byte code format of data which is used to read data in byte code format.
  2)FileInputStream:It is used to read data of file using Input stream methods.
  3)FileOutStream:In this we send or write data in file (in this we use Byte)
   
 */


//A code to read data of file.

// Loop 0 ->(!=-1)



//package for Input/Output
import java.io.*;

public class FileHandlingExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {

	        FileInputStream fin =new FileInputStream("E://data.txt");
	        int i=0;//intialize
	        while((i=fin.read())!=-1)//read file using fin.read till given condition will not reach -1
	        {
	           System.out.print((char)i);//conversion of i in character	
	        }
		}catch(Exception e) {
			System.out.print(e);//If file is not getting exception will raise.
		}
		
	    //Sending into a file
		try {
			FileOutputStream fout=new FileOutputStream("E://kiran.docx");
			String name=" Kiran and Niyaz attend today's class";
			
			byte b[]=name.getBytes();
			fout.write(b);
			
		}catch(Exception e) {
			
		}
		
	}

}

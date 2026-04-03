/**
 In this we handle data of file using java code .
 
 In java file handling can be perform by using some package which embed multiple
 class and interface used for file handling.
 
 Note:Java.io package
 
 #Input and output stream
 #stream :It is composed of bytes which data in byte or binary format.(Read or Write)
 #In java we can hold byte data using getBytes() method which can store each byte 
 in a array format.
 
 #FileInputStream (Read):This class is used to read data in binary format .
 In java we have to convert each byte into a character using data conversion.
 #Always embed File Handling code in try-catch block.
 
 throw->Multiple Exceptions(In this user will define which exception should raise
 using specific condition )
 
 datatype variablename=(converteddatatype) variable
 
 read()->It is a inbuild method to read each contents of file in byte.
 
 In this we put validation using 0th index(firstIndexOf()) and -1(LastIndexOf()).
 
 
 
 #FileOutPutStream(Write ):In this we send data in byte format but it will automatically
 contain in text using java inbuild properties
 
 
 */
package Javaclass;

/**
 * 
 */

import java.io.*;

public class FileHandlingExample2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			
			//ASCII uppercase-(65-A   & 90-Z)  lowercase-( 97-a  & 122-z)
			FileInputStream fin= new FileInputStream("E://kiran.txt");
			int i=0;//Initial
			while(( i=fin.read())!=-1) {
				System.out.print((char)i);
			}
			
			
		}catch(Exception e ) {
			System.out.println(e);
		}
	}

}

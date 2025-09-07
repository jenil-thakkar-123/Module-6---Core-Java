//Write a program to read and write content to a file using FileReader and FileWriter
package core1;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class P141 {
 public static void main(String [] args) throws IOException{
	 String msg="fill is created";
	 FileWriter f= new FileWriter("T2.txt");
	 f.write(msg);
	 f.flush();
	 f.close();
	 System.out.println("done");
	 
	 FileReader m=new FileReader("T2.txt");
	 int i;
	 while ((i = m.read()) != -1) {
			System.out.print((char)i);
		}		  
 }
}

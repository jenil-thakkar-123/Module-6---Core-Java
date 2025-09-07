//Implement a file copy program using FileInputStream and FileOutputStream
package core1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.*;

public class P162{
public static void main(String[] args){
 String sourceFile = "file.txt";
 String destinationFile = "copy.txt";
try (FileInputStream fis = new FileInputStream(sourceFile);
 FileOutputStream fos = new FileOutputStream(destinationFile)) {
int byteData;
while ((byteData = fis.read()) != -1){
fos.write(byteData);
}
System.out.println("File copied successfully from " + sourceFile + " to " + destinationFile);
}
catch(IOException e){
System.out.println("Error while copying file: " + e.getMessage());
}
}
}
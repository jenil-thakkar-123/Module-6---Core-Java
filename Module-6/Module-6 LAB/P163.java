//Create a program that reads from one file and writes the content to another file
package core1;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class P163 {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("input.txt");
            FileWriter fw = new FileWriter("output.txt");

            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);  
            }
            fr.close();
            fw.close();

            System.out.println("Content copied successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

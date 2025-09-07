//Implement a program that reads a file line by line using BufferedReader
package core1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class P142 {
    public static void main(String[] args) {
        String fileName = "T2.txt"; 

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("Reading file line by line:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}


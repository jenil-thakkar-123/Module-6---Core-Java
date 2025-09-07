//Write a program to demonstrate exception handling using try-catch-finally
package core1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class P121 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean error = false;

        try {
            System.out.println("Enter the number:");
            int a = sc.nextInt();  

            System.out.println("Enter the string:");
            String b = sc.next();  

            if (b.matches("\\d+")) {  
                throw new Exception("Number entered instead of string!");
            }

            System.out.println("Correct input! Number: " + a + ", String: " + b);
        } 
        catch (InputMismatchException e) {
            System.out.println("Invalid: You entered string instead of number.");
            error = true;
        } 
        catch (Exception e) {
            System.out.println("Invalid: " + e.getMessage());
            error = true;
        } 
        finally {
            if (error) {
                System.out.println("Finally block executed (error happened).");
            }
        }
    }
}


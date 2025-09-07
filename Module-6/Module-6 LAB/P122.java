//Implement multiple catch blocks for different types of exceptions.
package core1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class P122 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter a number:");
            int num = sc.nextInt();  

            int result = 100 / num;

            int[] arr = {10, 20, 30};
            System.out.println("Accessing index 5: " + arr[5]);

            System.out.println("Result is: " + result);
        }
        catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number only.");
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of range.");
        }
        catch (Exception e) {
            System.out.println(" Some other error occurred: " + e);
        }
    }
}

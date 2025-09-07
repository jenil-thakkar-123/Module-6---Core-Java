//Write a program to find if a number is even or odd using an if-else statement
package core1;
	import java.util.*;

	public class P031 {
		 public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter a number: ");
		        int num = sc.nextInt();

		        if (num % 2 == 0) {
		            System.out.println(num + " is Even");
		        } else {
		            System.out.println(num + " is Odd");
		        }
		        sc.close();
		}
	}



	
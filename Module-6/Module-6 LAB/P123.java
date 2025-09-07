//Create a custom exception class and use it in your program.
package core1;
import java.util.Scanner;

class Invalid extends Exception {
public Invalid(String message) {
super(message);
}
}
public class P123 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
try{
System.out.print("Enter age: ");
int age = sc.nextInt();
	if (age < 0 || age > 100) {
	throw new Invalid("Age must be between 0 and 100.");
	}
System.out.println("Valid age entered: "+ age);
} 
catch (Invalid e){
System.out.println("Custom Exception Caught: " + e.getMessage());
}
catch (Exception e) {
System.out.println("Some other error: " + e.getMessage());
}
finally {
sc.close();
System.out.println("finally block executed");
}
}
}



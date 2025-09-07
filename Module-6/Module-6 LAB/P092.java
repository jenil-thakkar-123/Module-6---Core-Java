//Implement runtime polymorphism by overriding methods in the child class.
package core1;
class one{
	public void user() {
		System.out.println("user data");
	}
	public void call() {
		System.out.println("call data");
	}
}
class override extends one {
	public void user() {
		System.out.println("user override");
	}
	public void call() {
		System.out.println("call ovderride");
	}
	}

public class P092 {
	public static void main(String[] args) {
	override o1=new override();
	o1.user();
	o1.call();
	
	}
}

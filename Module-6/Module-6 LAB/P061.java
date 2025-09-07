//Write a program demonstrating single inheritance
package core1;

class vehicle {
	public void car() {
		System.out.println("car veils 4");
	}
}
	class drive extends vehicle{
	public void bike() {
		
		System.out.println("bike veils 2");
	}
}
public class P061 {
public static void main(String args[] ) {
	drive v1=new drive();
	v1.bike();
	v1.car();
	
}
}

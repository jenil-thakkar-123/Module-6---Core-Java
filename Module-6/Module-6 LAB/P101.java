//Create an abstract class and implement its methods in a subclass.
package core1;
abstract class ANIMAL{
	public abstract void SOUND();
	
	public void sleep() {
		System.out.println("animal is sleeping");
	}
}
class CAT extends ANIMAL{
	public void SOUND() {
		System.out.println("cat meows");
	}
}
public class P101 {
	public static void main(String[] args) {
		CAT c1=new CAT();
		c1.SOUND();
		c1.sleep();
	}
}

//Demonstrate type casting (explicit and implicit).
package core1;

public class P023 {
public static void main(String[] args) {
		
    //implisite small to large
	byte p = 15;
	short q =p;
	System.out.println(q);
	
	//explisite large to small
	int j = 12;
	byte b1 = (byte)j;
	System.out.println(b1);
	
}
}

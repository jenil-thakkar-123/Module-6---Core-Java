//Implement method overloading by creating methods for different data types.
package core1;
class over{
	int add( int age){
	return age;
}
	String add(String name) {
		return name;
	}
}
public class P052 {
	public static void main(String[] args) {
		over o1=new over();
		System.out.println("age of student: " + o1.add(23));    
      System.out.println("name of student: " + o1.add("jenil"));    
	}
}


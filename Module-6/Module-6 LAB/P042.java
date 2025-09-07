//Create multiple constructors in a class and demonstrate constructor overloading.
package core1;

class Con {
	Con(){	
	}
	
	public void jay() {
        System.out.println("hello constructors");
    }
}
class Stu extends Con {
    public void jay() {
        System.out.println("Hello lab");
    }
}
public class P042 {
   public static void main(String[] args) {
       Stu l = new Stu(); 
       l.jay();            
      Con j=new Con();
      j.jay();
   }
}

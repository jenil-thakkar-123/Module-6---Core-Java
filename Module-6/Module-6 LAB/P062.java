//Create a class hierarchy and demonstrate multilevel inheritance
package core1;

  class animal{
	  public void cat() {
		  System.out.println("cat is black");
	  }
  }
	  class dog extends animal{
		  public void color() {
		  System.out.println("dog is white");
	  }
  }
	  class hours extends dog{
		  public void eat() {
			  System.out.println("eat the food");
		  }
	  }
	  public class P062 {
		  public static void main(String[] args) {
			  hours h1=new hours();
			  h1.eat();
			  h1.color();
			  h1.cat();
		  }
}

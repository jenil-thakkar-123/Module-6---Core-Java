//Create a class with static variables and methods to demonstrate their use.
package core1;

  class demo{
  	static int i =2;
  	public void demo1() {
  		System.out.println("call fun : "+i);
  	}
  	public static void run() {
  		System.out.println("runing : "+i);
  	}
  }
  public class P053 {
  	public static void main(String[] args) {
  		demo x = new demo();
  		x.demo1();
  		demo.run();
  	}
  }


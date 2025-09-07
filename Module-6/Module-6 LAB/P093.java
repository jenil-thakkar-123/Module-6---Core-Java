//Use the super keyword to call the parent class constructor and methods.
package core1;

class two {
  public void color() {
     System.out.println("Animal color");
 }
 public void sound() {
     System.out.println("Animal makes a sound");
 }
}
class three extends two {
 
  public void color() {
     super.color(); 
     System.out.println("show the color");
 }
 public void sound() {
     super.sound(); 
     System.out.println("volume speed");
 }
}
public class P093 {
 public static void main(String[] args) {
     three d = new three();
     d.color();
     d.sound();
}
}

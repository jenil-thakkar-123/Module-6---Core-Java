// Write a program that implements multiple interfaces in a single class
package core1;

interface Printable {
 void print();
 void show();
}
class Demo implements Printable {
 @Override
 public void print() {
     System.out.println("Printing from Printable table");
 }

 @Override
 public void show() {
     System.out.println("Showing from Showable table");
 }
}

public class P102 {
 public static void main(String[] args) {
     Demo obj = new Demo();
     obj.print();  
     obj.show(); 
 }
}


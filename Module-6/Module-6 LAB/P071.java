//Write a program to create and initialize an object using a parameterized constructor.

package core1;
class student{
  String name;
  int age;
  student(String name,int age){
	  this.name=name;
	  this.age=age;
		 }
  public void printinfo() {
	  
	  System.out.println(this.name);
	  System.out.println(this.age);
  }
}
	public class P071 {
	public static void main(String[] args) {
		student s1=new student("jenil",20);
		s1.printinfo();		
	}
	}




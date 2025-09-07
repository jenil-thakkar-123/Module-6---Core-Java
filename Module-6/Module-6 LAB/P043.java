//Implement a simple class with getters and setters for encapsulation.
package core1;

class STUD{
	private String name;
	private int rollno;
	STUD(){
		
	}
  STUD(String name,int rollno){
	  this.name=name;
	  this.rollno=rollno;
  }
public void setname(String name) {
	this.name=name;
}
public String getname() {
	return name; 
}
public void setrollno(int rollno) {
	this.rollno=rollno;
}
public int  getrollno() {
	return rollno; 
}
}
public class P043 {
  public static void main(String[] args) {
	  STUD l1=new STUD();
	  l1.setrollno(101);
	  l1.setname("jenil");
	  
	  System.out.println(l1.getname());
	  System.out.println(l1.getrollno());
	  
  }
}

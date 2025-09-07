//Implement thread synchronization using synchronized blocks or methods.
package core1;

class msg {

    public void show(String Name) {
  
    	synchronized (this) {
			for(int i=1;i<=3;i++) {
			System.out.println("hello"+Name);	
			}
		}
    }
}
class our1 extends Thread{
	msg m;
	String name;
	our1(msg m,String name){
		this.m=m;
		this.name=name;
	}
	public void run() {
		m.show(name);
	}
}
	public class P132{
	public void main(String[] args) {
		msg m=new msg();
		our1 t1=new our1(m,"jenil");
		our1 t2=new our1(m,"thakkar");
		
		t1.start();
		t2.start();
		
		
	}
}
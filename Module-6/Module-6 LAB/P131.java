//Write a program to create and run multiple threads using the Thread class.
package core1;

class MyThread extends Thread {
    private String threadName;

    MyThread(String name) {
        threadName = name;
    }
    public void run() {
            try {
            	for (int i = 1; i <= 5; i++) {
                    System.out.println(threadName + " is running, count: ");
                Thread.sleep(500); 
            	}
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        System.out.println(threadName + " has finished execution.");
    }
}
public class P131 {
    public static void main(String[] args) {
       
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        MyThread t3 = new MyThread("Thread-3");
        
        t1.start();
        t2.start();
        t3.start();
    }
}


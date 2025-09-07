//Use inter-thread  communication methods like wait(), notify(), and notifyAll().
package core1;

class Shared {
    private int data;
    private boolean available = false;

    public synchronized void produce(int value) {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        data = value;
        available = true;
        System.out.println("Produced: " + data);
        notify(); 
    }

    public synchronized void consume() {
        while (!available) { 
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Consumed: " + data);
        available = false;
        notify(); 
    }
}
class Producer extends Thread {
    Shared resource;

    Producer(Shared resource) {
        this.resource = resource;
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.produce(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Consumer extends Thread {
    Shared resource;

    Consumer(Shared resource) {
        this.resource = resource;
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.consume();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    } }
public class P133 {
    public static void main(String[] args) {
        Shared resource = new Shared();
        
        Producer p = new Producer(resource);
        Consumer c = new Consumer(resource);
        p.start();
        c.start();
    }
}


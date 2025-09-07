//Write a program that demonstrates inheritance using extends keyword
package core1;
class ani {
    public void cat() {
        System.out.println("cat is black");
    }

    public void dog() {
        System.out.println("dog is white");
    }
}

class Vehicle extends ani {
    public void car() {
        System.out.println("car is 5 seater");
    }
    public void bike() {
        System.out.println("bike is 2 seater");
    }
}
public class P091 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        v1.bike();
        v1.car();
        v1.cat();
        v1.dog();
    }
}

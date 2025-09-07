//Implement an interface for a real-world example,such as a payment gateway.
package core1;

interface Payment {
    public void pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount);
    }
}
class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount);
    }
}
public class P103 {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        p1.pay(1200.50);

        Payment p2 = new UpiPayment();
        p2.pay(2466);
    }
}




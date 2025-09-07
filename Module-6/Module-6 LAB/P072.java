//Demonstrate constructor overloading by passing different types of parameters.
package core1;
class Stude {
    private int rollNo;
    private String name;

    Stude() {
      
    }
    Stude(int rollNo) {
        this.rollNo = rollNo;
    }
        void display1() {
            System.out.println("Roll No: " + rollNo);
        }

    Stude(String name) {
        this.name = name;
    }
    void display2() {
        System.out.println("name: " + name);
    }

    Stude(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    void display3() {
        System.out.println("Roll No: " + rollNo + "Name: " + name);
    }
}

public class P072 {
    public static void main(String[] args) {
        Stude s2 = new Stude(101);
        s2.display1();
        Stude s3 = new Stude("Jenil");
        s3.display2();
        Stude s4 = new Stude(102, "tirth");
        s4.display3();
       
    }
}


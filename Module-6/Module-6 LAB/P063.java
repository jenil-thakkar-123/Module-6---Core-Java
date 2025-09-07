//Implement method overriding to show polymorphism in action.
package core1;
class Animal {
    void sound() {
        System.out.println("Animals make sounds.");
    }
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows.");
    }
}
public class P063  {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.sound();  

        Animal a2 = new Dog();
        a2.sound(); 
        
        Animal a3 = new Cat();
        a3.sound();  
    }
}


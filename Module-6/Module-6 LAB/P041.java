//Create a class Student with attributes(name, age) and a method to display the details.
package core1;

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}
    public class P041 {
    public static void main(String[] args) {
        Student s1 = new Student("Jenil", 20);
        s1.displayDetails();
    }
}

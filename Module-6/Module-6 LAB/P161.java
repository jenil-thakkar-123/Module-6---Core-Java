//Write a program to read input from the console using Scanner
package core1;

import java.util.Scanner;

public class P161 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hello " + name + "You age " + age + " years old.");

        sc.close();
    }
}

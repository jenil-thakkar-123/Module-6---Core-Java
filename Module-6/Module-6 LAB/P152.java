//Implement a program using HashSet to remove duplicate elements from a list.
package core1;

import java.util.ArrayList;
import java.util.HashSet;

public class P152 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple");
        list.add("Cherry");
        list.add("Banana");

        System.out.println("Original List: " + list);

        // Remove duplicates using HashSet
        HashSet<String> set = new HashSet<>(list);
        ArrayList<String> uniqueList = new ArrayList<>(set);

        System.out.println("List after removing duplicates: " + uniqueList);
    }
}


//Create a HashMap to store and retrieve key-value pairs.
package core1;

import java.util.HashMap;
import java.util.Map;

public class P153 {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        // Storing key-value pairs
        map.put(101, "Jenil");
        map.put(102, "jay");
        map.put(103, "neel");

        // Retrieving values using keys
        System.out.println("Value for key 102: " + map.get(102));

        // Display all key-value pairs
        System.out.println("\nAll key-value pairs:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }
}


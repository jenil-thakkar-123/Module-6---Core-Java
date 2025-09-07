//Create a program that demonstrates object serialization and deserialization.
package core1;
import java.io.*;

class old implements Serializable {
   private String name;
   private int id;
    
    old(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void display() {
        System.out.println("Name: " + name + "id: " + id);
    }
}

public class P143 {
    public static void main(String[] args) {
        String fileName = "student.per"; 
        old s1 = new old("Jenil", 20);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(s1);
            oos.close();
            System.out.println("Object has been serialized to " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            old s2 = (old) ois.readObject();
            System.out.println("Object has been deserialized from " + fileName);
            s2.display();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
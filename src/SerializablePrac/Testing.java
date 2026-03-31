package SerializablePrac;

import java.io.*;

public class Testing {
    static void main() throws IOException, ClassNotFoundException {
        Student s1 = new Student(3, "Ahnis","123456");
        FileOutputStream f1 = new FileOutputStream(s1.getId()+"student.ser");
        ObjectOutputStream out = new ObjectOutputStream(f1);
        out.writeObject(s1);  //  serialize

        out.close();
        f1.close();
        System.out.println("Object saved");

        FileInputStream file = new FileInputStream("3student.ser");
        ObjectInputStream in = new ObjectInputStream(file);

        Student s2 = (Student) in.readObject(); //  deserialize

        in.close();
        file.close();

        System.out.println(s2.getName() + " " + s2.getId()+" "+s2.getPassword() );
    }
}

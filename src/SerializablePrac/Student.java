package SerializablePrac;

import java.io.*;

public class Student implements Serializable {
    private int id;
    private String name;
    @Serial
    private static final long serialVersionUID = 1L;
    private String password;
    Student(int id, String name, String password){
        this.id = id;
        this.name = name;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setpassword(String password) {
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject(); // normal fields

        String encrypted = "xyz" + password;
        oos.writeObject(encrypted);
    }
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();

        String encrypted = (String) ois.readObject();
        this.password = encrypted.substring(3); // decrypt
    }
}

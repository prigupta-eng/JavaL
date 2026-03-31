package ExceptionHandlingPrac;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Task1 {
    static void main() {
        try{
            FileReader fr = new FileReader("Abc.txt");
            System.out.println("File opened successfully");

        }catch (FileNotFoundException e){
            System.out.println("File not found " + e);
        }
    }
}

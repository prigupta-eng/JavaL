package WorkingWithCollections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapPrac {

    public  static void main(String[] args){
//        HashMap<Integer, String> mp = new HashMap<>();
//        mp.put(0,"abc");
//        mp.put(1, "bcd");
//        mp.put(2, "Priyanshu");
//
////        mp.forEach((k,v)-> System.out.printf("Key %d Value %s \n",k,v ));
//        for (Map.Entry<Integer, String> entries : mp.entrySet()) {
//            System.out.println("Key : "+entries.getKey() + " value : " + entries.getValue());
//        }
        HashMap<Student, Integer> map = new HashMap<>();
        Student s1 = new Student(1, "Abc");
        Student s2 = new Student(2, "Bcd");
        Student s3 = new Student(3, "Priyanshu");
        map.put(s1, 90);
        map.put(s2, 95);
        map.put(s3, 80);
        map.put(s2, 35);


        for (Map.Entry<Student, Integer> entry : map.entrySet()) {
            Student key = entry.getKey();
            String name = key.getName();

             System.out.println("student name : "+ name + " value : "+ entry.getValue());
        }

    }
}

package Comparator_Comparable;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student implements Comparable<Student>{
    final String name;
    int marks;
    Student(String name, int marks){
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student s) {
        return s.marks - this.marks;
    }

    static void main() {
        List<Student> list = new ArrayList<>();

        list.add(new Student("A", 90));
        list.add(new Student("Z", 65));
        list.add(new Student("B", 70));
        list.add(new Student("C", 80));


//        Collections.sort(list); // uses compareTo()


//        Collections.sort(list, new SortByName());
        Collections.sort(list, (a,b)->{
            return a.name.compareTo(b.name);
        });
        for (Student s : list) {
            System.out.println(s.name + " " + s.marks);
        }

    }
}

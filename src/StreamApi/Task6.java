package StreamApi;

import java.util.*;
import java.util.stream.Collectors;


//convert a map of students grouped by grade level to a flat list of all student names
public class Task6 {
    static void main() {
        record Student(String name){}
        Map<String, List<Student>> studentsByGrade = new HashMap<>();
        studentsByGrade.put("Grade 10", Arrays.asList(new Student("Alice"), new Student("Bob")));
        studentsByGrade.put("Grade 11", Arrays.asList(new Student("Charlie"), new Student("David")));


        List<String> collect = studentsByGrade.values().stream()
                .flatMap(Collection::stream)
                .map(Student::name)
                .collect(Collectors.toList());


        System.out.println(collect);
    }
}

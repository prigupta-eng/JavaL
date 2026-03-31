package WorkingWithCollections;

import java.util.*;


class MyComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer o1, Integer o2) {
        return o1 - o2;
    }
}

record Person(int id, String name, int age)
 implements Comparable<Person> {
    @Override
    public int compareTo(Person o) {
        return Integer.compare(this.id, o.id);
    }
}


public class ListPrac {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(2);
        Collections.sort(list);
        list.sort(Integer::compare);
        System.out.println(list);

//        List<Person> persons = new ArrayList<>();
//        persons.add(new Person(1, "Ahnis", 23));
//        persons.add(new Person(0, "Pulkit", 27));
//        persons.add(new Person(3, "Akshit", 21));
//        persons.add(new Person(2, "Priyanshu", 22));
//        SortedSet<Person> sortedSet = new TreeSet<>(persons);
//        System.out.println(sortedSet);
//        System.out.println(persons);
    }

}
package StreamApi;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;



//Given a list of numbers and a range (e.g., 1 to 10), find the missing numbers in the range.
public class Task10 {
    static void main() {
//        List<Integer> numberList = Arrays.asList(1, 3, 5, 7, 9);
//        Set<Integer> integerSet = new HashSet<>(numberList);
//
//        List<Integer> collect = IntStream.rangeClosed(1, 9)
//                .filter(item -> !integerSet.contains(item))
//                .boxed()
//                .toList();
//
//        System.out.println(collect);


        //Given a list of integers, find the most frequent element.
        List<Integer> numberList = Arrays.asList(3, 5, 3, 7, 5,5,7,7, 3, 5);
//        Optional<Integer> i = numberList.stream()
//                .collect(Collectors.groupingBy(
//                        n -> n, Collectors.counting()
//                ))
//                .entrySet()
//                .stream()
//                .max(Map.Entry.comparingByValue())
//                .map(Map.Entry::getKey);
//
//        System.out.println(i);
        //create a map number with their frequencies and sort in ascending order of their frequencies


        List<Map.Entry<Integer, Long>> list = numberList.stream()
                .collect(Collectors.groupingBy(
                        n -> n, Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry::getKey))
                .toList();
        System.out.println(list);

    }
}

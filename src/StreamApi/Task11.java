package StreamApi;

import java.util.*;
import java.util.stream.Collectors;

//Question: Given a list of words, find the longest word.
public class Task11 {
    static void main() {
        List<String> wordList = Arrays.asList("apple", "banana", "grape", "watermelon","pear", "kiwi");
//        Optional<String> max = wordList.stream()
//                .max(Comparator.comparingInt(String::length));
//        System.out.println(max);
//
//        Map<String, Integer> collect = wordList.stream()
//                .collect(Collectors.toMap(
//                        word -> word,
//                        String::length
//                ));
//        System.out.println(collect);

        //Question: Given a list of words, group them by their length.
//        Map<Integer, List<String>> collect = wordList.stream()
//                .collect(Collectors.groupingBy(String::length));
//        System.out.println(collect);

    }
}

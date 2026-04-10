package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task15 {
    static void main() {
        List<String> wordList = Arrays.asList("madam", "racecar", "apple", "level", "banana");
        List<String> collect = wordList.stream()
                .filter(word -> {
                    String lower = word.toLowerCase();
                    return new StringBuilder(lower).reverse().toString().equals(lower);
                })
                .collect(Collectors.toList());
        System.out.println(collect);


    }
}

package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Question: Given a list of integers with duplicates, remove the duplicates but keep the original order.
public class Task13 {
    static void main() {
        List<Integer> numberList = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> collect = numberList.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}

package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
//Given a list of integers flatten all the list and sort them in ascending order

public class Task2 {
    static void main() {
        List<List<Integer>> list = Arrays.asList(
                Arrays.asList(1,9,3),
                Arrays.asList(4,5,2)
        );

        List<Integer> collect = list.stream()
                .flatMap(sublist -> sublist.stream())
                .sorted()
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}

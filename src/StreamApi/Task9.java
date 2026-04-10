package StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

//Given a list of salaries, find the second-highest salary.
public class Task9 {
    static void main() {
        List<Integer> salaryList = Arrays.asList(3000, 10000, 20000, 15000);
        Optional<Integer> first = salaryList.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println(first);
    }
}

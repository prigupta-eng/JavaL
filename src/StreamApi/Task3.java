package StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//Given a list of sentences, find the longest sentence based on the word count
public class Task3 {
    static void main() {
        List<String> sentenceList = Arrays.asList(
                "This is a short sentence.",
                "Here is another sentence with more words.",
                "This is the longest sentence among them all, with the most words."
        );

        Optional<String> max = sentenceList.stream()
                .max(Comparator.comparingInt(   s -> s.split("\\s+").length));

        System.out.println(max);
    }
}

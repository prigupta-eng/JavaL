package StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamQuestions1 {
    static void main() {
        List<Integer> list  = Arrays.asList(1,2,3,4,5);
//        List<Integer>sortedNumber = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(sortedNumber);


//        List<Integer>evenNumber = list.stream().filter(n->n%2 == 0).toList();
//        System.out.println(evenNumber);

//        int maxNumber = list.stream().max(Integer::compare).orElse(0);
//        System.out.println(maxNumber);

//        List<String> names = Arrays.asList("Alice", "Bob", "Annie", "Alex", "Charlie");
//        List<String> filteredNames = names.stream().filter(name->name.startsWith("A")).collect(Collectors.toList());
//        System.out.println(filteredNames);

////      Q.Find First Non-Repeated Character in a String
//        String input = "swisss";
//        Optional<Character> firstNonRepeated = input.chars().mapToObj(c->(char)c)
//                .filter(c->input.indexOf(c) == input.lastIndexOf(c)).findFirst();
//        System.out.println(firstNonRepeated);

////        Q6. Convert List of Strings to Uppercase
//        List<String > names = Arrays.asList("java", "stream", "api");
//        List<String> upperCaseNames = names.stream().map(String::toUpperCase).collect(Collectors.toList());
//        System.out.println(upperCaseNames);

////        Q7. Sum of Numbers in a List
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//        int total = numbers.stream().mapToInt(Integer::intValue).sum();
//        System.out.println(total);

////        8. Check if Any String Matches a Condition
//        List<String > names = Arrays.asList("java", "stream", "api");
//        boolean containsApi = names.stream().anyMatch(s-> s.contains("api"));
//        System.out.println(containsApi);


//Peek Operation
//        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Date", "Fig");
//
//        List<String> modifiedList =
//                fruits.stream()
//                        .filter(fruit -> fruit.startsWith("B"))
//                        .peek(fruit -> System.out.println("Filtered Fruit: " + fruit))
//                        .map(String::toUpperCase)
//                        .peek(uppercasedFruit -> System.out.println("Uppercased Fruit: " + uppercasedFruit))
//                        .collect(Collectors.toList());
//
//        System.out.println("Modified List: " + modifiedList);



    }
}

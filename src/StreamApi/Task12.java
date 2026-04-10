package StreamApi;

import java.util.Optional;

//Question: Find the first non-repeated character in a string.
public class Task12 {

    static void main() {
        String str = "swiss";
        Optional<Character> first = str.chars().
                mapToObj(c -> (char) c)
                .filter(c -> str.indexOf(c) == str.lastIndexOf(c))
                .findFirst();

        System.out.println(first);


    }

}

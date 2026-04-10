package StreamApi;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class StreamTask1 {
    static void main() {
        record Transaction(String id, String category, double amount, String currency, String status) {
        }

        List<Transaction> transactions = Arrays.asList(
                new Transaction("T1", "Electronics", 1200.0, "USD", "COMPLETED"),
                new Transaction("T2", "Books", 45.0, "USD", "COMPLETED"),
                new Transaction("T3", "Electronics", 800.0, "USD", "PENDING"),
                new Transaction("T4", "Grocery", 150.0, "USD", "COMPLETED"),
                new Transaction("T5", "Books", 25.0, "USD", "CANCELLED"),
                new Transaction("T6", "Electronics", 2500.0, "USD", "COMPLETED")
        );

//        List<String> electronics = transactions.stream()
//                .filter(transaction -> transaction.category().equals("Electronics")
//                        && transaction.status().equals("COMPLETED"))
//                .map(Transaction::id)
//                .toList();
//        System.out.println(electronics);
//
//        List<String> list = transactions.stream()
//                .filter(transaction -> transaction.category().equals("Electronics")
//                        && transaction.status().equals("PENDING"))
//                .map(Transaction::id).toList();
//        System.out.println(list);
//        double cancelled = transactions.stream()
//                .filter(transaction -> !transaction.status().equals("CANCELLED"))
//                .mapToDouble(Transaction::amount)
//                .sum();
//
//        System.out.println(cancelled);
//        Map<String, Long> categoryCounts = transactions.stream()
//                .collect(groupingBy(Transaction::category, // Key: The category name
//                        counting()));
//
//        System.out.println(categoryCounts);
//
//        DoubleSummaryStatistics stats = transactions.stream().collect(summarizingDouble(Transaction::amount));
//        System.out.println(stats);
        List<List<String>> groups = List.of(
                List.of("Alice", "Bob", "Charlie"),
                List.of("David", "Eve"),
                List.of("Frank", "Grace", "Heidi")
        );
        System.out.println("before flattening");
        System.out.println(groups);

        List<String> names = groups.stream()
                .flatMap(List::stream).collect(Collectors.toList());
        System.out.println(names);
    }
}

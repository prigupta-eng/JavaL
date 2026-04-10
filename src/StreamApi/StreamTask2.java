package StreamApi;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingDouble;

public class StreamTask2 {
    static void main() {
        record Transaction(String id, String category, double amount, String status) {}
        record Store(String name, List<Transaction> history) {}

        List<Store> stores = List.of(
                new Store("Store A", List.of(
                        new Transaction("T1", "Electronics", 1200.0, "COMPLETED"),
                        new Transaction("T2", "Books", 45.0, "COMPLETED")
                )),
                new Store("Store B", List.of(
                        new Transaction("T3", "Electronics", 2500.0, "COMPLETED"),
                        new Transaction("T4", "Grocery", 150.0, "PENDING"),
                        new Transaction("T5", "Grocery", 300.0, "COMPLETED")
                ))
        );
        stores.forEach(System.out::println);
        Map<String, Double> flattenedTransaction = stores.stream()
                .flatMap(store -> store.history.stream())
                .collect(Collectors.groupingBy(Transaction::category,
                        Collectors.averagingDouble(Transaction::amount)));
        System.out.println(flattenedTransaction);

        Map<String, Double> collect = stores.stream().flatMap(store -> store.history.stream())
                .collect(groupingBy(t -> t.category() + " [" + t.status() + "]", // Create a combined Key,
                        summingDouble((Transaction::amount))));

        System.out.println(collect);

        Map<String, Double> collect1 = stores.stream().flatMap(store -> store.history.stream())
                .filter(transaction -> transaction.status().equals("COMPLETED"))
                .collect(groupingBy(Transaction::category, summingDouble(Transaction::amount)));
        System.out.println(collect1);

    }
}

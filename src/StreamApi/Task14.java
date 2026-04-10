package StreamApi;

import java.util.*;
import java.util.stream.Collectors;

//Given a list of Product objects, calculate the average price for each category.
public class Task14 {
    static void main() {
        record Product(String item, String category, int price){}
        List<Product> productList = Arrays.asList(
                 new Product("Laptop", "Electronics", 1500),
                 new Product("Phone", "Electronics", 800),
                 new Product("Shirt", "Clothing", 50),
                 new Product("Jacket", "Clothing", 120));

        Map<String, Double> collect = productList.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.averagingDouble(Product::price)
                ));

        System.out.println(collect);

        Map<String, Optional<Product>> collect1 = productList.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.maxBy(Comparator.comparingInt(Product::price))
                ));

        System.out.println(collect1);

        Map<String, Product> collect2 = productList.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(Product::price)),
                                Optional::get
                        )
                ));

        System.out.println(collect2);
    }
}

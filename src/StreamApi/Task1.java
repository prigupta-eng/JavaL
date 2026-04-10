package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Given the list of products find the count of product in each category
public class Task1 {
    static void main() {
        record  Product(String item, String category){}
        List<Product> productList = Arrays.asList(
                new Product("Laptop", "Electronics"),
                new Product("Phone", "Electronics"),
                new Product("Shirt", "Clothing"),
                new Product("Jacket", "Clothing")
        );
        Map<String, Long> collect = productList
                .stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.counting()));

        System.out.println(collect);


    }
}

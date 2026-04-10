package StreamApi;

import java.util.*;
import java.util.stream.Collectors;

//Group products by category and find the most expensive product in each category
public class Task4 {
    static void main() {
//        record Product(String item, String category, int price){}
//        List<Product> productList = Arrays.asList(
//                    new Product("Laptop", "Electronics", 1500),
//                    new Product("Phone", "Electronics", 800),
//                    new Product("Shirt", "Clothing", 50),
//                    new Product("Jacket", "Clothing", 120));
//
//        Map<String, Optional<Product>> collect = productList.stream()
//                .collect(Collectors.groupingBy(
//                        Product::category,
//                        Collectors.maxBy(Comparator.comparingInt(Product::price))));
//       collect.forEach((key,value)-> System.out.println(value));

//
        //Given a list with potential null values, filter out all null values and collect the remaining elements.
        List<String> listWithNulls = Arrays.asList("apple", null, "banana", null, "cherry");
        List<String> collect = listWithNulls.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}

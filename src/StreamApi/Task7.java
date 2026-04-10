package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Given a list of product object with a quantity field check if all products are available (i.e. quantity > 0)
public class Task7 {
    static void main() {
        record Product(String item, int quantity){}
        
        List<Product> productList = Arrays.asList(
                new Product("Laptop", 10),
                new Product("Phone", 0),
                new Product("Shirt", 5));


        List<Product> collect = productList.stream()
                .filter(product -> product.quantity > 0)
                .collect(Collectors.toList());
        System.out.println(collect);

    }

}


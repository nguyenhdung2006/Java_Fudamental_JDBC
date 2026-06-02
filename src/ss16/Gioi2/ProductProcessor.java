package ss16.Gioi2;

import java.util.List;
import java.util.function.Predicate;

public interface ProductProcessor {

    // abstract method
    double calculateTotalValue(List<Product> products);

    // static method
    static void printProductList(List<Product> products) {

        System.out.println("\n===== DANH SACH SAN PHAM =====");

        for (Product product : products) {
            System.out.println(product);
        }
    }

    // default method
    default boolean hasExpensiveProduct(List<Product> products) {

        Predicate<Product> expensiveProduct =
                product -> product.getPrice() > 100;

        return products.stream()
                .anyMatch(expensiveProduct);
    }
}
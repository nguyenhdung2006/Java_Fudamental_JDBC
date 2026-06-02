package ss16.Gioi2;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 1500));
        products.add(new Product("Mouse", 50));
        products.add(new Product("Keyboard", 120));
        products.add(new Product("Headphone", 80));

        ProductProcessor processor = new ProductProcessorImpl();

        // kiểm tra sản phẩm > 100
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Co san pham dat tien (>100)");
        } else {
            System.out.println("Khong co san pham dat tien");
        }

        // tính tổng giá trị sản phẩm
        double total = processor.calculateTotalValue(products);

        System.out.println("\nTong gia tri san pham: " + total);

        // in danh sách sản phẩm
        ProductProcessor.printProductList(products);
    }
}
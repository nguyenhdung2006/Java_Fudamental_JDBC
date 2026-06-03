package ss16.Gioi2;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {

    @Override
    public double calculateTotalValue(List<Product> products) {

        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}

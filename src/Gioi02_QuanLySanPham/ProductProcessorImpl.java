package Gioi02_QuanLySanPham;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {

    @Override
    public double calculateTotalValue(List<Product> products) {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public void printProductList(List<Product> products) {
        products.forEach(System.out::println);
    }
}

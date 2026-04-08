package Lab9;
import java.util.*;
import java.util.stream.Collectors;

class Product {
    private String name;
    private String category;
    private int price;
    public Product(String name, String category, int price) {
        this.name = name; this.category = category; this.price = price;
    }
    public String getCategory() { return category; }
    public int getPrice() { return price; }
    @Override
    public String toString() { return name + " (" + price + ")"; }
}

public class ProductAnalyzer {
    public Map<String, List<Product>> analyze(List<Product> products) {
        return products.stream()
                .filter(p -> p.getPrice() > 1000)
                .sorted(Comparator.comparing(Product::getCategory)
                        .thenComparing(Comparator.comparing(Product::getPrice).reversed()))
                .collect(Collectors.groupingBy(Product::getCategory));
    }
}
package HashMapTask;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<String, Product> products = new HashMap<>();

    // Добавление товара
    public void addProduct(Product product) {
        products.put(product.getProductCode(), product);
    }

    // Удаление товара по коду
    public boolean removeProduct(String productCode) {
        return products.remove(productCode) != null;
    }

    // Поиск товара по коду
    public Product findProduct(String productCode) {
        return products.get(productCode);
    }

    // Вывод всех товаров
    public void printAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Инвентарь пуст.");
            return;
        }
        for (Product product : products.values()) {
            System.out.println(product);
        }
    }
}

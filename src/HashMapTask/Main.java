package HashMapTask;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        inventory.addProduct(new Product("P001", "Ноутбук", 10));
        inventory.addProduct(new Product("P002", "Мышь беспроводная", 35));
        inventory.addProduct(new Product("P003", "Клавиатура механическая", 18));

        System.out.println("Все товары на складе:");
        inventory.printAllProducts();

        System.out.println("\nПоиск товара с кодом P002:");
        Product found = inventory.findProduct("P002");
        System.out.println(found != null ? "Найден: " + found : "Товар не найден");

        System.out.println("\nУдаление товара с кодом P001...");
        boolean removed = inventory.removeProduct("P001");
        System.out.println(removed ? "Товар успешно удалён." : "Товар с таким кодом не найден.");

        System.out.println("\nОбновлённый список товаров:");
        inventory.printAllProducts();
    }
}

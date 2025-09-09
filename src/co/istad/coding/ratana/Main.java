package co.istad.coding.ratana;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product("PRO-001", "Phone", 999.99, true);
        Product product2 = new Product("PRO-002", "Laptop", 1499.99, false);
        Product product3 = new Product("PRO-003", "Monitor", 299.99, true);

        product1.isProductAvailable();
        product2.isProductAvailable();
        product3.isProductAvailable();
    }

}

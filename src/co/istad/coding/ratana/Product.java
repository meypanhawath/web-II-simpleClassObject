package co.istad.coding.ratana;

public class Product {
    String code;
    String name;
    double price;
    boolean status;

    public Product (String code, String name, double price, boolean status) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.status = status;
    }

    public void isProductAvailable() {
        if (status) {
            System.out.printf("Product code: %s, Product name: %s, Product price: %f, Product status: %s%n", code, name, price, status);
        } else {
            System.out.printf("Product %s is not available.%n", code);
        }
    }
}

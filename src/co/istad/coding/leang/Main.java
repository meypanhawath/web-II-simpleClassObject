package co.istad.coding.leang;

public class Main {
    public static void main(String[] args) {
        Invoice invoice1 = new Invoice("INV-001", 5000, 10);
        System.out.println("Discount: " + invoice1.findDiscount());

    }
}
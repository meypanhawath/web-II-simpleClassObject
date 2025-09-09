package co.istad.coding.leang;

public class Invoice {
    String id;
    double totalAmount;
    double discount;


    public Invoice(String id, double totalAmount, double discount) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.discount = discount;
    }

    public double findDiscount() {
        return (totalAmount * discount) / 100;
    }
}

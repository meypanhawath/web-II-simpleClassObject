package co.istad.coding.watana;

public class Triangle {
    double base;
    double height;

    public Triangle (double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double findArea() {
        return (base * height) / 2;
    }
}

package co.istad.coding.loong;

public class Salary {
    String name;
    double rate;
    int hours;

    public Salary (String name, double rate, int hours) {
        this.name = name;
        this.rate = rate;
        this.hours = hours;
    }

    public double findSalary() {
        return rate * hours;
    }
}

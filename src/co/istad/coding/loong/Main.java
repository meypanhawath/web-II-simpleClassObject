package co.istad.coding.loong;

public class Main {
    public static void main(String[] args) {
        Salary salary1 = new Salary("Chan Chhaya", 15.5, 160);
        System.out.println("Salary of " + salary1.name + ": $" + salary1.findSalary());
    }
}

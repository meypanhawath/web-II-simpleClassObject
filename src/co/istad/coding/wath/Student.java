package co.istad.coding.wath;

public class Student {
    String id;
    String name;
    String dob;
    boolean status;

    public Student(String id, String name, String dob, boolean status) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.status = status;
    }

    public void displayStudent() {
        System.out.println("=== Student Information ===");
        System.out.printf("ID: %s, Name: %s, DOB: %s, Status: %s%n", id, name, dob, status);
    }
}

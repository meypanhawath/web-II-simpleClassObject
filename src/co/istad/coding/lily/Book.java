package co.istad.coding.lily;

public class Book {
    String id;
    String title;
    String author;

    public Book (String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public Book () {
        this.id = "Unknown";
        this.title = "Unknown";
        this.author = "Unknown";
    }
}

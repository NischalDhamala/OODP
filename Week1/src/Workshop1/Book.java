package Workshop1;

public class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book [Title: \"" + title + "\", Author: " + author + ", Year: " + year + "]";
    }

    public static void main(String[] args) {
        Book myBook = new Book("Effective Java", "Joshua Bloch", 2018);
        System.out.println(myBook);
    
    }
    }
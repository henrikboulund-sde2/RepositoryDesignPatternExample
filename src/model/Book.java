package model;

/**
 * Entity class representing a Book.
 * The repository pattern works with entities like this one.
 */
public class Book {

    private int id;
    private String title;
    private String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return String.format("Book[id=%d, title='%s', author='%s']", id, title, author);
    }
}
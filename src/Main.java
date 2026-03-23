import model.Book;
import repository.BookRepository;
import repository.InMemoryBookRepository;

import java.util.List;
import java.util.Optional;

/**
 * Demonstrates the Repository Design Pattern.
 *
 * Key idea: Main only talks to the BookRepository interface.
 * It has no idea whether data lives in memory, a file, or a database.
 */
public class Main {

    public static void main(String[] args) {

        // Depend on the interface, not the implementation
        BookRepository repository = new InMemoryBookRepository();

        // --- Save ---
        System.out.println("=== Saving books ===");
        repository.save(new Book(1, "Clean Code", "Robert C. Martin"));
        repository.save(new Book(2, "The Pragmatic Programmer", "David Thomas"));
        repository.save(new Book(3, "Refactoring", "Martin Fowler"));
        repository.save(new Book(4, "Design Patterns", "Erich Gamma"));

        // --- Find all ---
        System.out.println("\n=== All books ===");
        List<Book> allBooks = repository.findAll();
        allBooks.forEach(System.out::println);

        // --- Find by ID ---
        System.out.println("\n=== Find book with id=2 ===");
        Optional<Book> found = repository.findById(2);
        found.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Not found")
        );

        // --- Find by author ---
        System.out.println("\n=== Books by Martin Fowler ===");
        List<Book> byAuthor = repository.findByAuthor("Martin Fowler");
        byAuthor.forEach(System.out::println);

        // --- Delete ---
        System.out.println("\n=== Deleting book with id=1 ===");
        repository.delete(1);

        System.out.println("\n=== All books after deletion ===");
        repository.findAll().forEach(System.out::println);

        // --- Find missing ---
        System.out.println("\n=== Find deleted book with id=1 ===");
        repository.findById(1).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Not found")
        );
    }
}
package repository;

import model.Book;
import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of BookRepository.
 *
 * Stores books in a HashMap — useful for testing and demos.
 * Swapping this for a database-backed implementation requires
 * no changes elsewhere in the application.
 */
public class InMemoryBookRepository implements BookRepository {

    // Internal storage: the rest of the app never sees this
    private final Map<Integer, Book> store = new HashMap<>();

    @Override
    public void save(Book book) {
        store.put(book.getId(), book);
    }

    @Override
    public Optional<Book> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return store.values().stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(int id) {
        store.remove(id);
    }
}
package repository;

import model.Book;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Book entities.
 *
 * The repository pattern hides data access details behind this interface.
 * The rest of the application only depends on this contract — not on
 * how or where the data is actually stored.
 */
public interface BookRepository {

    void save(Book book);

    Optional<Book> findById(int id);

    List<Book> findAll();

    List<Book> findByAuthor(String author);

    void delete(int id);
}
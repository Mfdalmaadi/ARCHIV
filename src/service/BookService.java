package service;

import repository.BookRepository;
import model.Book;
import java.util.List;

public class BookService {
    private BookRepository repo = new BookRepository();

    public List<Book> getAll() throws Exception {
        return repo.findAll();
    }
}

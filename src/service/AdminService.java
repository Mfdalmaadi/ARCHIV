package service;

import repository.*;
import model.*;
import java.util.List;

public class AdminService {

    private BookRepository bookRepo = new BookRepository();
    private UserRepository userRepo = new UserRepository();

    public void addBook(String title, String author, int quantity) throws Exception {
        bookRepo.save(new Book(null, title, author, quantity));
    }

    public void deleteBook(Long id) throws Exception {
        bookRepo.delete(id);
    }

    public List<User> getAllUsers() throws Exception {
        return userRepo.findAll();
    }

    public void deleteUser(Long id) throws Exception {
        userRepo.delete(id);
    }
    public void updateBook(Long id, String title, String author, int quantity) throws Exception {
        bookRepo.update(new Book(id, title, author, quantity));
    }

}

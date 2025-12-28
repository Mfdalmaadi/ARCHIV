package service;

import repository.UserRepository;
import model.*;

public class AuthService {
    private UserRepository repo = new UserRepository();

    public void registerClient(String email, String password) throws Exception {
        repo.save(new Client(null, email, password), "CLIENT");
    }

    public User login(String email, String password) throws Exception {
        return repo.findByEmailAndPassword(email, password);
    }
}

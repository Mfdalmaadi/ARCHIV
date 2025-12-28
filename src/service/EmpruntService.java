package service;

import repository.EmpruntRepository;
import model.Emprunt;

public class EmpruntService {
    private EmpruntRepository repo = new EmpruntRepository();

    public void borrow(Long userId, Long bookId) throws Exception {
        repo.borrow(new Emprunt(userId, bookId));
    }
}

package model;

import enums.EmpruntStatus;
import java.time.LocalDate;

public class Emprunt {
    private Long id;
    private Long userId;
    private Long bookId;
    private LocalDate borrowDate;
    private EmpruntStatus status;

    public Emprunt(Long userId, Long bookId) {
        this.userId = userId;
        this.bookId = bookId;
        this.borrowDate = LocalDate.now();
        this.status = EmpruntStatus.EN_COURS;
    }

    public Long getUserId() { return userId; }
    public Long getBookId() { return bookId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public EmpruntStatus getStatus() { return status; }
}

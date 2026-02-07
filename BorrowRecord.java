import java.time.LocalDate;

public class BorrowRecord {
    String userName;
    int bookId;
    LocalDate borrowDate;
    LocalDate returnDate;

    public BorrowRecord(String userName, int bookId) {
        this.userName = userName;
        this.bookId = bookId;
        this.borrowDate = LocalDate.now();
        this.returnDate = null;
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
    }
}

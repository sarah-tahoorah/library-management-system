import java.util.ArrayList;

import LibraryManagementSystem.Book;

public class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<BorrowRecord> records = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        for (Book b : books) {
            System.out.println(
                b.getBookId() + " | " +
                b.getTitle() + " | " +
                b.getAuthor() + " | " +
                (b.isAvailable() ? "Available" : "Borrowed")
            );
        }
    }

    public void searchBook(String keyword) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(keyword) ||
                b.getAuthor().equalsIgnoreCase(keyword)) {

                System.out.println("Found: " + b.getTitle() +
                        " (" + (b.isAvailable() ? "Available" : "Borrowed") + ")");
            }
        }
    }

    public void borrowBook(int bookId, String userName) {
        for (Book b : books) {
            if (b.getBookId() == bookId && b.isAvailable()) {
                b.setAvailable(false);
                records.add(new BorrowRecord(userName, bookId));
                System.out.println("Book borrowed successfully!");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    public void returnBook(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId && !b.isAvailable()) {
                b.setAvailable(true);

                for (BorrowRecord r : records) {
                    if (r.bookId == bookId && r.returnDate == null) {
                        r.returnBook();
                        break;
                    }
                }

                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Invalid return request.");
    }

    public void showBorrowHistory() {
        for (BorrowRecord r : records) {
            System.out.println(
                r.userName + " borrowed book ID " + r.bookId +
                " on " + r.borrowDate +
                (r.returnDate != null ? " | Returned on " + r.returnDate : " | Not returned")
            );
        }
    }
}

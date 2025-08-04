package main.model.person;

import main.model.book.Book;
import main.model.book.enums.BookStatus;
import main.model.person.enums.ReaderLimit;

import java.time.LocalDate;
import java.util.*;

public class Reader extends Person {
    private final ReaderLimit readerLimit;
    private final Set<Book> books;
    private final String readerId;
    private static int nextId = 1;

    public Reader(String name, ReaderLimit readerLimit) {
        super(name);
        this.readerLimit = readerLimit;
        this.books = new HashSet<>();
        this.readerId = "K" + String.format("%03d", nextId++);
    }

    public void borrowBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (books.size() >= readerLimit.getMaxBooks()) {
            throw new IllegalStateException(
                    String.format("Cannot borrow more than %d books with %s limit",
                            readerLimit.getMaxBooks(),
                            readerLimit.name())
            );
        }

        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new IllegalStateException(
                    String.format("Book '%s' is not available for borrowing. Current status: %s",
                            book.getTitle(),
                            book.getStatus().name())
            );
        }

        books.add(book);
        book.updateStatus(BookStatus.BORROWED);
        System.out.println(
                String.format("Book '%s' has been successfully borrowed. Remaining limit: %d books",
                        book.getTitle(),
                        readerLimit.getMaxBooks() - books.size())
        );
    }

    public void returnBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (!books.remove(book)) {
            throw new IllegalStateException(
                    String.format("Book '%s' was not borrowed by this reader", book.getTitle())
            );
        }

        book.updateStatus(BookStatus.AVAILABLE);
        System.out.println(String.format("Book '%s' has been successfully returned", book.getTitle()));
    }

    public void showBorrowedBooks() {
        if (books.isEmpty()) {
            System.out.println("No books are currently borrowed by: " + getName());
            return;
        }

        System.out.println("Borrowed books of " + getName() + ":");
        books.forEach(Book::display);
    }

    public void payFine(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Fine amount must be greater than 0!");
        }
        System.out.println(
    "=====================\n" +
    "FINE PAYMENT RECEIPT\n" +
    "=====================\n" +
    "Reader: " + getName() + "\n" +
    "Reader ID: " + getReaderId() + "\n" +
    String.format("Amount Paid: ₺%.2f\n", amount) +
    "Date: " + LocalDate.now() + "\n" +
    "====================="
);
    }

    @Override
    public String whoyouare() {
        return String.format("Reader: %s (ID: %s) (Borrowed books: %d/%d)",
                getName(), getReaderId(), books.size(), readerLimit.getMaxBooks());
    }

    public Set<Book> getBorrowedBooks() {
        return Collections.unmodifiableSet(books);
    }

    public String getReaderId() {
        return readerId;
    }

    public ReaderLimit getReaderLimit() {
        return readerLimit;
    }

    public int getRemainingBookLimit() {
        return readerLimit.getMaxBooks() - books.size();
    }

    public void showBook() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}

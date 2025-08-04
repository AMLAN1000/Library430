package main.model.library;

import main.model.book.Book;
import main.model.book.builder.BookBuilder;
import main.model.book.enums.BookStatus;
import main.model.person.Reader;
import main.model.person.enums.ReaderLimit;
import org.junit.Before;
import org.junit.Test;

import java.util.Set;

import static org.junit.Assert.*;

public class LibraryTest {

    private Library library;
    private Book book1;
    private Book book2;
    private Reader reader1;
    private Reader reader2;

    @Before
    public void setUp() {
        library = new Library();

        book1 = new BookBuilder("Book One", "Author A")
                .price(100)
                .edition("1st")
                .build();

        book2 = new BookBuilder("Book Two", "Author B")
                .price(150)
                .edition("2nd")
                .build();

        // Use exact enum constants you defined:
        reader1 = new Reader("Reader One", ReaderLimit.STANDART);
        reader2 = new Reader("Reader Two", ReaderLimit.VIP);

        library.newBook(book1);
        library.newBook(book2);

        library.addReader(reader1);
        library.addReader(reader2);
    }

    @Test
    public void testGetBook_ValidId_ReturnsBook() {
        Book retrieved = library.getBook(book1.getBookID());
        assertEquals(book1, retrieved);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetBook_NullId_Throws() {
        library.getBook(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetBook_EmptyId_Throws() {
        library.getBook("   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetBook_NonExistingId_Throws() {
        library.getBook("non-existing-id");
    }

    @Test
    public void testGetReader_ValidId_ReturnsReader() {
        Reader r = library.getReader(reader1.getReaderId());
        assertEquals(reader1, r);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetReader_NullId_Throws() {
        library.getReader(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetReader_EmptyId_Throws() {
        library.getReader("   ");
    }

    @Test(expected = IllegalStateException.class)
    public void testGetReader_NonExistingId_Throws() {
        library.getReader("non-existing-id");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNewBook_NullBook_Throws() {
        library.newBook(null);
    }

    @Test(expected = IllegalStateException.class)
    public void testNewBook_DuplicateBook_Throws() {
        library.newBook(book1);  // already added in setUp
    }

    @Test
    public void testDeleteBook_Success() {
        library.deleteBook(book2.getBookID());
        assertFalse(library.getBooks().containsKey(book2.getBookID()));
    }

    @Test(expected = IllegalStateException.class)
    public void testDeleteBook_BorrowedBook_Throws() {
        library.lendBook(book1.getBookID(), reader1.getReaderId());
        library.deleteBook(book1.getBookID());
    }

    @Test
    public void testUpdateBook_ReplacesBook() {
        String bookId = book1.getBookID();
        library.updateBook(bookId, "Updated Title", "Updated Author", 200, "3rd");
        Book updated = library.getBook(bookId);
        assertEquals("Updated Title", updated.getTitle());
        assertEquals("Updated Author", updated.getAuthor());
        assertEquals(200, updated.getPrice(), 0.01);
        assertEquals("3rd", updated.getEdition());
    }

    @Test
    public void testLendBook_Success() {
        library.lendBook(book2.getBookID(), reader2.getReaderId());
        Book lentBook = library.getBook(book2.getBookID());
        assertEquals(BookStatus.BORROWED, lentBook.getStatus());
        assertTrue(reader2.getBorrowedBooks().contains(lentBook));
    }

    @Test(expected = IllegalStateException.class)
    public void testLendBook_BookNotAvailable_Throws() {
        library.lendBook(book1.getBookID(), reader1.getReaderId());
        // Try lending again while borrowed
        library.lendBook(book1.getBookID(), reader2.getReaderId());
    }

    @Test
    public void testTakeBackBook_Success() {
        library.lendBook(book1.getBookID(), reader1.getReaderId());
        library.takeBackBook(book1.getBookID(), reader1.getReaderId());
        Book returnedBook = library.getBook(book1.getBookID());
        assertEquals(BookStatus.AVAILABLE, returnedBook.getStatus());
        assertFalse(reader1.getBorrowedBooks().contains(returnedBook));
    }

    @Test
    public void testShowBook() {
        // Just verify it runs without exception
        library.showBook();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddReader_NullReader_Throws() {
        library.addReader(null);
    }

    @Test(expected = IllegalStateException.class)
    public void testAddReader_DuplicateReader_Throws() {
        library.addReader(reader1);
    }

    @Test
    public void testDeleteReader_Success() {
        library.deleteReader(reader2.getReaderId());
        assertFalse(library.getReaders().containsKey(reader2.getReaderId()));
    }

    @Test(expected = IllegalStateException.class)
    public void testDeleteReader_WithBorrowedBooks_Throws() {
        library.lendBook(book2.getBookID(), reader1.getReaderId());
        library.deleteReader(reader1.getReaderId());
    }

    @Test
    public void testUpdateReader_Success() {
        library.updateReader(reader1.getReaderId(), "New Name", "New Address", "1234567890", ReaderLimit.VIP);
        Reader updated = library.getReader(reader1.getReaderId());
        assertEquals("New Name", updated.getName());
        assertEquals(ReaderLimit.VIP, updated.getReaderLimit());
    }

    @Test
    public void testGetAvailableBooks() {
        Set<Book> availableBooks = library.getAvailableBooks();
        assertTrue(availableBooks.contains(book1));
        assertTrue(availableBooks.contains(book2));

        library.lendBook(book1.getBookID(), reader1.getReaderId());

        Set<Book> afterLend = library.getAvailableBooks();
        assertFalse(afterLend.contains(book1));
        assertTrue(afterLend.contains(book2));
    }

    @Test
    public void testToString() {
        String result = library.toString();
        assertTrue(result.contains("books="));
        assertTrue(result.contains("okuyucular="));
    }
}

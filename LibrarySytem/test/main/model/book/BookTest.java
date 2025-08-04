package main.model.book;

import main.model.book.builder.BookBuilder;
import main.model.book.enums.BookStatus;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class BookTest {

    private Book book;

    @Before
    public void setUp() {
        BookBuilder builder = new BookBuilder("1984", "George Orwell")
                .price(120.0)
                .edition("Second")
                .dateOfPurchase(LocalDate.of(2023, 5, 20));

        book = builder.build();
    }

    @Test
    public void testConstructorInitializesFieldsCorrectly() {
        assertNotNull(book.getBookID());
        assertEquals("George Orwell", book.getAuthor());
        assertEquals("1984", book.getTitle());
        assertEquals(120.0, book.getPrice(), 0.01);
        assertEquals("Second", book.getEdition());
        assertEquals(BookStatus.AVAILABLE, book.getStatus());
        assertEquals(0, book.getBorrowCount());
        assertNull(book.getDueDate()); // dueDate should be null initially
    }

    @Test
    public void testChangeOwnerSetsBorrowedStatusAndDueDate() {
        book.changeOwner("Alice");
        assertEquals(BookStatus.BORROWED, book.getStatus());
        assertEquals(LocalDate.now().plusDays(14), book.getDueDate());
        assertEquals(1, book.getBorrowCount());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testChangeOwnerThrowsOnNull() {
        book.changeOwner(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testChangeOwnerThrowsOnEmptyString() {
        book.changeOwner("  ");
    }

    @Test
    public void testUpdateStatusToAvailableClearsDueDate() {
        book.changeOwner("User");
        assertNotNull(book.getDueDate());

        book.updateStatus(BookStatus.AVAILABLE);
        assertEquals(BookStatus.AVAILABLE, book.getStatus());
        assertNull(book.getDueDate());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateStatusThrowsOnNull() {
        book.updateStatus(null);
    }

    @Test
    public void testIsOverdueReturnsFalseWhenNotBorrowed() {
        assertFalse(book.isOverdue());
    }

    @Test
    public void testIsOverdueReturnsFalseWhenDueDateNotPassed() {
        book.changeOwner("Ali");
        assertFalse(book.isOverdue());
    }

   

    @Test
    public void testEqualsAndHashCode() {
        BookBuilder otherBuilder = new BookBuilder("1984", "George Orwell")
                .price(120.0)
                .edition("Second")
                .dateOfPurchase(LocalDate.of(2023, 5, 20));

        Book otherBook = otherBuilder.build();

        assertNotEquals(book, otherBook); // Different UUIDs => different objects
        assertNotEquals(book.hashCode(), otherBook.hashCode());

        assertEquals(book, book); // Object equals itself
    }

    @Test
    public void testToStringContainsKeyInfo() {
        String str = book.toString();
        assertTrue(str.contains("title='1984'"));
        assertTrue(str.contains("author='George Orwell'"));
        assertTrue(str.contains("status=AVAILABLE"));
    }
    @Test
    public void testDisplayPrintsToConsole() {
        System.out.println("== Test: Book Display Output ==");
        book.display();
    }
}

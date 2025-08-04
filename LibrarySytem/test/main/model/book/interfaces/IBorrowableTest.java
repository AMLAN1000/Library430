package main.model.book.interfaces;

import main.model.book.Book;
import main.model.book.enums.BookStatus;
import main.model.book.builder.BookBuilder;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class IBorrowableTest {

    private Book book;

    @Before
    public void setUp() {
        book = new BookBuilder("Test Book", "Test Author")
                .price(100)
                .edition("1st")
                .build();
    }

    @Test
    public void testInitialStatusIsAvailable() {
        assertEquals(BookStatus.AVAILABLE, book.getStatus());
        assertNull(book.getDueDate());
        assertEquals("Mevcut", book.getOwner());
    }

    @Test
    public void testChangeOwnerUpdatesStatusAndDueDate() {
        book.changeOwner("John Doe");

        assertEquals(BookStatus.BORROWED, book.getStatus());
        assertEquals("Ödünç", book.getOwner());
        assertNotNull(book.getDueDate());
        assertTrue(book.getDueDate().isAfter(java.time.LocalDate.now()));
        assertEquals(1, book.getBorrowCount());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testChangeOwnerWithNullThrowsException() {
        book.changeOwner(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testChangeOwnerWithEmptyStringThrowsException() {
        book.changeOwner("   ");
    }

    @Test
    public void testUpdateStatusToAvailableClearsDueDate() {
        book.changeOwner("John Doe");  // now borrowed

        book.updateStatus(BookStatus.AVAILABLE);

        assertEquals(BookStatus.AVAILABLE, book.getStatus());
        assertNull(book.getDueDate());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateStatusWithNullThrowsException() {
        book.updateStatus(null);
    }

    @Test
    public void testIsOverdueReturnsTrueIfPastDueDate() {
        book.changeOwner("John Doe");

        // Manually set dueDate to past date for testing overdue
        java.lang.reflect.Field dueDateField;
        try {
            dueDateField = Book.class.getDeclaredField("dueDate");
            dueDateField.setAccessible(true);
            dueDateField.set(book, java.time.LocalDate.now().minusDays(1));
        } catch (Exception e) {
            fail("Reflection error: " + e.getMessage());
        }

        assertTrue(book.isOverdue());
    }

    @Test
    public void testIsOverdueReturnsFalseIfNotPastDueDate() {
        book.changeOwner("John Doe");

        // Due date is in future by default
        assertFalse(book.isOverdue());
    }
}

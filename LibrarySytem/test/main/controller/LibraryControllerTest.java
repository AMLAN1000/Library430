package main.controller;

import main.model.book.Book;
import main.model.book.builder.BookBuilder;
import main.model.library.Library;
import main.model.person.enums.ReaderLimit;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class LibraryControllerTest {

    private Library library;
    private LibraryController controller;

    @Before
    public void setUp() {
        library = new Library();
        controller = new LibraryController(library);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNewBook_WithEmptyTitle_ShouldThrow() {
        controller.addNewBook("", "Author", 10.0, "First");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNewBook_WithNullAuthor_ShouldThrow() {
        controller.addNewBook("Title", null, 10.0, "First");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNewBook_WithNegativePrice_ShouldThrow() {
        controller.addNewBook("Title", "Author", -5.0, "First");
    }

    @Test
    public void testAddNewBook_ValidBook_ShouldAddToLibrary() {
        controller.addNewBook("Title", "Author", 20.0, "First");
        Map<String, Book> books = library.getBooks();

        assertEquals(1, books.size());
        Book book = books.values().iterator().next();
        assertEquals("Title", book.getTitle());
        assertEquals("Author", book.getAuthor());
        assertEquals(20.0, book.getPrice(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDeleteBook_WithEmptyId_ShouldThrow() {
        controller.deleteBook("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUpdateBook_WithEmptyId_ShouldThrow() {
        controller.updateBook("", "NewTitle", "NewAuthor", 10.0, "Second");
    }

    @Test
    public void testUpdateBook_ValidBook_ShouldUpdate() {
        controller.addNewBook("OldTitle", "OldAuthor", 10.0, "First");
        Book book = library.getBooks().values().iterator().next();

        controller.updateBook(book.getBookID(), "NewTitle", "NewAuthor", 15.0, "Second");
        Book updated = library.getBook(book.getBookID());

        assertEquals("NewTitle", updated.getTitle());
        assertEquals("NewAuthor", updated.getAuthor());
        assertEquals(15.0, updated.getPrice(), 0.01);
        assertEquals("Second", updated.getEdition());
    }

  
}

package main.model.person;

import main.model.book.Book;
import main.model.book.builder.BookBuilder;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class AuthorTest {

    private Author author;
    private Book book1;
    private Book book2;

    @Before
    public void setUp() {
        author = new Author("Orhan Pamuk");

        book1 = new BookBuilder("Book One", "Orhan Pamuk")
                .price(120)
                .edition("1st")
                .build();

        book2 = new BookBuilder("Book Two", "Orhan Pamuk")
                .price(150)
                .edition("2nd")
                .build();
    }

    @Test
    public void testNewBook_AddsBook() {
        author.newBook(book1);
        assertEquals(1, author.getBookCount());
        List<Book> books = author.getBooks();
        assertTrue(books.contains(book1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNewBook_NullBook_Throws() {
        author.newBook(null);
    }

    @Test
    public void testShowBook_NoBooks() {
        // Just ensure no exception is thrown and message printed
        author.showBook();
    }

    @Test
    public void testShowBook_WithBooks() {
        author.newBook(book1);
        author.newBook(book2);
        author.showBook();
    }

    @Test
    public void testGetBooks_ReturnsUnmodifiableList() {
        author.newBook(book1);
        List<Book> books = author.getBooks();
        assertEquals(1, books.size());

        // Trying to modify the returned list should throw UnsupportedOperationException
        try {
            books.add(book2);
            fail("Expected UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            // expected
        }
    }

    @Test
    public void testWhoyouare_ReturnsCorrectString() {
        assertEquals("Yazar: Orhan Pamuk", author.whoyouare());
    }

    @Test
    public void testToString_ReturnsExpectedFormat() {
        author.newBook(book1);
        String toString = author.toString();
        assertTrue(toString.contains("Orhan Pamuk"));
        assertTrue(toString.contains("kitapSayisi=1"));
    }

    @Test
    public void testEquals_SameName_ReturnsTrue() {
        Author other = new Author("Orhan Pamuk");
        assertTrue(author.equals(other));
    }

    @Test
    public void testEquals_DifferentName_ReturnsFalse() {
        Author other = new Author("Elif Şafak");
        assertFalse(author.equals(other));
    }

    @Test
    public void testHashCode_SameName_SameHash() {
        Author other = new Author("Orhan Pamuk");
        assertEquals(author.hashCode(), other.hashCode());
    }

    @Test
    public void testHashCode_DifferentName_DifferentHash() {
        Author other = new Author("Elif Şafak");
        assertNotEquals(author.hashCode(), other.hashCode());
    }
}

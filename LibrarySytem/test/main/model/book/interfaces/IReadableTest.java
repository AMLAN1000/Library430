package main.model.book.interfaces;

import main.model.book.Book;
import main.model.book.builder.BookBuilder;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class IReadableTest {

    private Book book;

    @Before
    public void setUp() {
        book = new BookBuilder("Test Book Title", "Test Author")
                .price(100)
                .edition("1st Edition")
                .build();
    }

    @Test
    public void testGetTitle() {
        assertEquals("Test Book Title", book.getTitle());
    }

    @Test
    public void testGetAuthor() {
        assertEquals("Test Author", book.getAuthor());
    }

    @Test
    public void testDisplayAndGetDisplayInfo() {
        // Test getDisplayInfo contains expected parts
        String displayInfo = book.getDisplayInfo();
        assertTrue(displayInfo.contains("Kitap ID:"));
        assertTrue(displayInfo.contains("Başlk: Test Book Title"));
        assertTrue(displayInfo.contains("Yazar: Test Author"));
        assertTrue(displayInfo.contains("Fiyat: ₺100.00"));
        assertTrue(displayInfo.contains("Baskı: 1st Edition"));
        assertTrue(displayInfo.contains("Durum: Mevcut"));
        assertTrue(displayInfo.contains("Satın Alma Tarihi:"));

        // Just call display() to make sure no exceptions (prints to console)
        book.display();
    }
}

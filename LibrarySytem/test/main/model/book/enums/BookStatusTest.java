package main.model.book.enums;

import org.junit.Test;
import static org.junit.Assert.*;

public class BookStatusTest {

    @Test
    public void testBookStatusValues() {
        BookStatus[] statuses = BookStatus.values();
        assertEquals(4, statuses.length);
        assertEquals(BookStatus.AVAILABLE, statuses[0]);
        assertEquals(BookStatus.BORROWED, statuses[1]);
        assertEquals(BookStatus.MAINTENANCE, statuses[2]);
        assertEquals(BookStatus.LOST, statuses[3]);
    }

    @Test
    public void testDisplayNames() {
        assertEquals("Mevcut", BookStatus.AVAILABLE.getDisplayName());
        assertEquals("Ödünç", BookStatus.BORROWED.getDisplayName());
        assertEquals("Restore", BookStatus.MAINTENANCE.getDisplayName());
        assertEquals("Kayıp", BookStatus.LOST.getDisplayName());
    }
}

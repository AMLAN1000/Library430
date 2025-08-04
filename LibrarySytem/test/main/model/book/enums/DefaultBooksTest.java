package main.model.book.enums;

import main.model.book.Book;
import main.model.book.StudyBooks;
import main.model.book.builder.BookBuilder;
import main.model.book.builder.JournalBuilder;
import main.model.book.builder.StudyBookBuilder;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class DefaultBooksTest {



    @Test
    public void testSpecificBookProperties() {
        // Test Java Programming book (StudyBooks subclass)
        Book javaBook = DefaultBooks.JAVA_PROGRAMLAMA.createBook();
        assertTrue(javaBook instanceof StudyBooks);
        StudyBooks studyBook = (StudyBooks) javaBook;
        assertEquals("Java ile Programlamaya Giriş", studyBook.getTitle());
        assertEquals("Ahmet Yılmaz", studyBook.getAuthor());
        assertEquals("Bilgisayar Programlama", studyBook.getSubject());
        assertEquals("123-1234567890", studyBook.getIsbn());
        assertEquals(1, studyBook.getGrade());
        assertEquals("Kodlab", studyBook.getPublisher());
        assertEquals(120.00, studyBook.getPrice(), 0.01);

        // Test a BookBuilder created book
        Book tutunamayanlar = DefaultBooks.TUTUNAMAYANLAR.createBook();
        assertEquals("Tutunamayanlar", tutunamayanlar.getTitle());
        assertEquals("Oğuz Atay", tutunamayanlar.getAuthor());
        assertEquals(85.00, tutunamayanlar.getPrice(), 0.01);
        assertEquals("İletişim Klasikleri", tutunamayanlar.getEdition());

        // Test JournalBuilder created book (should be Book or subclass if any)
        Book bilimTeknik = DefaultBooks.BILIM_TEKNIK.createBook();
        assertNotNull(bilimTeknik);
        assertEquals("Bilim ve Teknik", bilimTeknik.getTitle());
        assertEquals("TÜBİTAK", bilimTeknik.getAuthor());
    }

    
}

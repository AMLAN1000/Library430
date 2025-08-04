package main.model.book;

import main.model.book.builder.StudyBookBuilder;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class StudyBooksTest {

    private StudyBooks studyBook;

    @Before
    public void setUp() {
        // Create builder and build StudyBooks instance
        StudyBookBuilder builder = new StudyBookBuilder("Physics Textbook", "Dr. Smith")
                .subject("Physics")
                .isbn("123-1234567890")
                .grade(10)
                .publisher("Science Pub");

        studyBook = builder.build();
    }

    @Test
    public void testConstructorInitializesFieldsCorrectly() {
        assertNotNull(studyBook.getBookID());
        assertEquals("Dr. Smith", studyBook.getAuthor());
        assertEquals("Physics Textbook", studyBook.getTitle());

        // StudyBooks specific fields
        assertEquals("Physics", studyBook.getSubject());
        assertEquals("123-1234567890", studyBook.getIsbn());
        assertEquals(10, studyBook.getGrade());
        assertEquals("Science Pub", studyBook.getPublisher());
    }

    @Test
    public void testDisplayInfoContainsAllFields() {
        String displayInfo = studyBook.getDisplayInfo();
        assertTrue(displayInfo.contains("Physics"));
        assertTrue(displayInfo.contains("123-1234567890"));
        assertTrue(displayInfo.contains("10"));
        assertTrue(displayInfo.contains("Science Pub"));
    }

    @Test
    public void testToStringContainsCorrectInfo() {
        String str = studyBook.toString();
        assertTrue(str.contains("DersKitabı"));
        assertTrue(str.contains(studyBook.getBookID()));
        assertTrue(str.contains("Physics"));
        assertTrue(str.contains("Science Pub"));
    }

    @Test
    public void testEqualsAndHashCode() {
        StudyBookBuilder builder2 = new StudyBookBuilder("Physics Textbook", "Dr. Smith")
                .subject("Physics")
                .isbn("123-1234567890")
                .grade(10)
                .publisher("Science Pub");

        StudyBooks studyBook2 = builder2.build();

        // Different instances should NOT be equal (different UUID)
        assertNotEquals(studyBook, studyBook2);
        assertNotEquals(studyBook.hashCode(), studyBook2.hashCode());

        // Same instance equals itself
        assertEquals(studyBook, studyBook);
        assertEquals(studyBook.hashCode(), studyBook.hashCode());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuilderThrowsForInvalidISBN() {
        new StudyBookBuilder("Title", "Author")
                .subject("Math")
                .isbn("invalid-isbn")  // Invalid ISBN format
                .grade(5)
                .publisher("Pub")
                .build();
    }

    @Test(expected = IllegalStateException.class)
    public void testBuilderThrowsIfMissingRequiredFields() {
        new StudyBookBuilder("Title", "Author")
                // Missing subject, isbn, grade, publisher
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuilderThrowsForInvalidGrade() {
        new StudyBookBuilder("Title", "Author")
                .subject("Math")
                .isbn("123-1234567890")
                .grade(13)  // Invalid grade > 12
                .publisher("Pub")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuilderThrowsForEmptyPublisher() {
        new StudyBookBuilder("Title", "Author")
                .subject("Math")
                .isbn("123-1234567890")
                .grade(5)
                .publisher("")  // Empty publisher string
                .build();
    }
}

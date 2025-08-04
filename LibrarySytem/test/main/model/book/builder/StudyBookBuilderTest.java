package main.model.book.builder;

import main.model.book.StudyBooks;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class StudyBookBuilderTest {

    private StudyBookBuilder builder;

    @Before
    public void setUp() {
        builder = (StudyBookBuilder) new StudyBookBuilder("Matematik 8. Sınıf", "Ahmet Yılmaz")
                .subject("Matematik")
                .isbn("123-1234567890")
                .grade(8)
                .publisher("Milli Eğitim Yayınları")
                .price(50.0)
                .edition("2. Baskı")
                .dateOfPurchase(java.time.LocalDate.of(2023, 9, 1));
    }

    @Test
    public void testStudyBookBuilderCreatesValidStudyBook() {
        StudyBooks book = builder.build();

        assertEquals("Matematik 8. Sınıf", book.getTitle());
        assertEquals("Ahmet Yılmaz", book.getAuthor());
        assertEquals("Matematik", book.getSubject());
        assertEquals("123-1234567890", book.getIsbn());
        assertEquals(8, book.getGrade());
        assertEquals("Milli Eğitim Yayınları", book.getPublisher());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidISBNThrowsException() {
        new StudyBookBuilder("Fizik", "Mehmet Can")
                .subject("Fizik")
                .isbn("invalid-isbn")  // Wrong format
                .grade(10)
                .publisher("Fen Yayınları")
                .price(45.0)
                .edition("1. Baskı")
                .dateOfPurchase(java.time.LocalDate.of(2023, 8, 10))
                .build();
    }

    // Changed from IllegalArgumentException to IllegalStateException
    @Test(expected = IllegalStateException.class)
    public void testMissingSubjectThrowsException() {
        new StudyBookBuilder("Kimya", "Ali Veli")
                .isbn("123-1234567890")
                .grade(9)
                .publisher("Kimya Yayınevi")
                .price(40.0)
                .edition("1. Baskı")
                .dateOfPurchase(java.time.LocalDate.of(2023, 6, 20))
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidGradeThrowsException() {
        new StudyBookBuilder("Biyoloji", "Canan Koç")
                .subject("Biyoloji")
                .isbn("123-1234567890")
                .grade(0)  // Invalid grade
                .publisher("Biyoloji Yayıncılık")
                .price(60.0)
                .edition("1. Baskı")
                .dateOfPurchase(java.time.LocalDate.of(2023, 7, 10))
                .build();
    }

  
}

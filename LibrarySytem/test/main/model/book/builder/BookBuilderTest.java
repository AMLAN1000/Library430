package main.model.book.builder;

import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class BookBuilderTest {

 

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfNameIsNull() {
        new BookBuilder(null, "Author")
                .price(10)
                .edition("1st")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfNameIsEmpty() {
        new BookBuilder("  ", "Author")
                .price(10)
                .edition("1st")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfAuthorIsNull() {
        new BookBuilder("Book Title", null)
                .price(10)
                .edition("1st")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfAuthorIsEmpty() {
        new BookBuilder("Book Title", "  ")
                .price(10)
                .edition("1st")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfPriceNegative() {
        new BookBuilder("Book Title", "Author")
                .price(-1)
                .edition("1st")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfEditionIsNull() {
        new BookBuilder("Book Title", "Author")
                .price(10)
                .edition(null)
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBuildFailsIfEditionIsEmpty() {
        new BookBuilder("Book Title", "Author")
                .price(10)
                .edition("  ")
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDateOfPurchaseCannotBeFuture() {
        new BookBuilder("Book Title", "Author")
                .price(10)
                .edition("1st")
                .dateOfPurchase(LocalDate.now().plusDays(1)) // Future date
                .build();
    }

    @Test
    public void testOptionalFieldsSetCorrectly() {
        BookBuilder builder = new BookBuilder("Test Book", "Test Author")
                .price(15.5)
                .edition("2nd")
                .dateOfPurchase(LocalDate.of(2022, 1, 1))
                .journalSubject("Science")
                .issn("1234-5678")
                .volume(5)
                .issue(2)
                .subject("Math")
                .isbn("123-1234567890")
                .grade(10)
                .publisher("Publisher X");

        assertEquals("Science", builder.getJournalSubject());
        assertEquals("1234-5678", builder.getIssn());
        assertEquals(5, builder.getVolume());
        assertEquals(2, builder.getIssue());
        assertEquals("Math", builder.getSubject());
        assertEquals("123-1234567890", builder.getIsbn());
        assertEquals(10, builder.getGrade());
        assertEquals("Publisher X", builder.getPublisher());
    }

}

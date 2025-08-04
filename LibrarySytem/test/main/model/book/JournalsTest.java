package main.model.book;

import main.model.book.builder.JournalBuilder;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class JournalsTest {

    private Journals journal;

    @Before
    public void setUp() {
        journal = new JournalBuilder("Science Journal", "John Doe")
                .journalSubject("Physics")
                .issn("1234-567X")
                .volume(12)
                .issue(3)
                .build();
    }

    @Test
    public void testFieldsAreSetCorrectly() {
        assertEquals("Science Journal", journal.getTitle());
        assertEquals("John Doe", journal.getAuthor());
        assertEquals("Physics", journal.getJournalSubject());
        assertEquals("1234-567X", journal.getIssn());
        assertEquals(12, journal.getVolume());
        assertEquals(3, journal.getIssue());
    }

    @Test
    public void testToStringContainsInfo() {
        String str = journal.toString();
        assertTrue(str.contains("Dergi"));
        assertTrue(str.contains(journal.getBookID()));
        assertTrue(str.contains("Physics"));
        assertTrue(str.contains("12"));
        assertTrue(str.contains("3"));
    }

    @Test
    public void testEqualsAndHashCode() {
        JournalBuilder builder2 = new JournalBuilder("Science Journal", "John Doe")
                .journalSubject("Physics")
                .issn("1234-567X")
                .volume(12)
                .issue(3);

        Journals journal2 = builder2.build();

        // Different instances are NOT equal because bookID is different
        assertNotEquals(journal, journal2);
        assertNotEquals(journal.hashCode(), journal2.hashCode());

        // Same instance equals itself
        assertEquals(journal, journal);
        assertEquals(journal.hashCode(), journal.hashCode());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testJournalSubjectCannotBeNullOrEmpty() {
        new JournalBuilder("Title", "Author")
                .journalSubject("")
                .issn("1234-567X")
                .volume(1)
                .issue(1)
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIssnFormatValidation() {
        new JournalBuilder("Title", "Author")
                .journalSubject("Math")
                .issn("invalid-issn")
                .volume(1)
                .issue(1)
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVolumeMustBePositive() {
        new JournalBuilder("Title", "Author")
                .journalSubject("Math")
                .issn("1234-567X")
                .volume(0)  // Invalid volume
                .issue(1)
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIssueMustBePositive() {
        new JournalBuilder("Title", "Author")
                .journalSubject("Math")
                .issn("1234-567X")
                .volume(1)
                .issue(0)  // Invalid issue
                .build();
    }

    @Test(expected = IllegalStateException.class)
    public void testBuildFailsIfRequiredFieldsMissing() {
        new JournalBuilder("Title", "Author")
                // Missing journalSubject, issn, volume, issue
                .build();
    }
}

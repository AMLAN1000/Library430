package main.model.book.builder;

import main.model.book.Journals;
import org.junit.Test;

import static org.junit.Assert.*;

public class JournalBuilderTest {

    @Test
    public void testSuccessfulJournalCreation() {
        JournalBuilder builder = new JournalBuilder("Bilimsel Dergi", "Ahmet Yılmaz")
                .journalSubject("Bilim ve Teknoloji")
                .issn("1234-567X")
                .volume(1)
                .issue(1);

        Journals journal = builder.build();

        assertNotNull(journal);
        assertEquals("Bilim ve Teknoloji", journal.getJournalSubject());
        assertEquals("1234-567X", journal.getIssn());
        assertEquals(1, journal.getVolume());
        assertEquals(1, journal.getIssue());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidIssnThrowsException() {
        new JournalBuilder("Hatalı ISSN", "Yazar")
                .journalSubject("Tıp")
                .issn("abcd-efgh");  // Invalid ISSN format
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyJournalSubjectThrowsException() {
        new JournalBuilder("Dergi", "Yazar")
                .journalSubject(""); // Empty subject
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeVolumeThrowsException() {
        new JournalBuilder("Dergi", "Yazar")
                .journalSubject("Fizik")
                .issn("1234-567X")
                .volume(-5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroIssueThrowsException() {
        new JournalBuilder("Dergi", "Yazar")
                .journalSubject("Kimya")
                .issn("1234-567X")
                .volume(2)
                .issue(0);
    }

    @Test(expected = IllegalStateException.class)
    public void testBuildFailsWithMissingFields() {
        JournalBuilder builder = new JournalBuilder("Eksik Alan", "Yazar");
        builder.build();  // journalSubject, issn, volume, issue all missing
    }
}

package main.model.book;

import main.model.book.builder.StudyBookBuilder;

public class StudyBooks extends Book {
    private final String subject;
    private final String isbn;
    private final int grade;
    private final String publisher;

    public StudyBooks(StudyBookBuilder builder) {
        super(builder);
        this.subject = builder.getSubject();
        this.isbn = builder.getIsbn();
        this.grade = builder.getGrade();
        this.publisher = builder.getPublisher();
    }

    public String getSubject() {
        return subject;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getGrade() {
        return grade;
    }

    public String getPublisher() {
        return publisher;
    }

    @Override
    public void display() {
        super.display();
      System.out.println(String.format(
    "Ders Kitabı Detayları:\n" +
    "Konu: %s\n" +
    "ISBN: %s\n" +
    "Sınıf: %d\n" +
    "Yayıncı: %s\n",
    subject, isbn, grade, publisher));

    }

    @Override
    public String getDisplayInfo() {
        return super.getDisplayInfo() + String.format(
    "\n\nTextbook Details:\n" +
    "Subject: %s\n" +
    "ISBN: %s\n" +
    "Grade: %d\n" +
    "Publisher: %s\n",
    subject, isbn, grade, publisher);

    }

    @Override
    public String toString() {
        return String.format("DersKitabı{id='%s', ad='%s', konu='%s', sınıf=%d, yayıncı='%s'}",
                getBookID(), getTitle(), subject, grade, publisher);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StudyBooks)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return getBookID().hashCode();
    }

    public Object getDateOfPurchase() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
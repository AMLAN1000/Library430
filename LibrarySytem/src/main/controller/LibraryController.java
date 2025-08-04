package main.controller;

import main.model.book.Book;
import main.model.book.builder.BookBuilder;
import main.model.book.builder.JournalBuilder;
import main.model.book.builder.StudyBookBuilder;
import main.model.book.enums.BookStatus;
import main.model.library.Library;
import main.model.person.Faculty;
import main.model.person.Reader;
import main.model.person.Student;
import main.model.person.builder.FacultyBuilder;
import main.model.person.builder.StudentBuilder;
import main.model.person.enums.ReaderLimit;

import java.time.LocalDate;
import java.util.*;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;

public class LibraryController {
    private final Library library;

    public LibraryController(Library library) {
        this.library = library;
    }

    public void addNewBook(String title, String author, double price, String edition) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty!");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be empty!");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative!");
        }

        Book newBook = new BookBuilder(title, author)
                .price(price)
                .edition(edition)
                .build();

        library.newBook(newBook);
    }

    public Map<String, Book> getAllBooks() {
        return library.getBooks();
    }

    public Set<Book> getAvailableBooks() {
        return library.getAvailableBooks();
    }

    public void deleteBook(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty!");
        }

        Book book = library.getBook(bookId);
        if (book.getStatus() == BookStatus.BORROWED) {
            throw new IllegalStateException("Cannot delete a borrowed book!");
        }
        library.deleteBook(bookId);
    }

    public void updateBook(String bookId, String newTitle, String newAuthor, double newPrice, String newEdition) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty!");
        }
        library.updateBook(bookId, newTitle, newAuthor, newPrice, newEdition);
    }

    public void updateBookStatus(String bookId, BookStatus newStatus) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty!");
        }
        if (newStatus == null) {
            throw new IllegalArgumentException("New status cannot be null!");
        }

        Book book = library.getBook(bookId);
        if (book.getStatus() == BookStatus.BORROWED) {
            throw new IllegalStateException("Cannot change status of a borrowed book!");
        }

        book.updateStatus(newStatus);
    }

    public void addNewJournal(String title, String author, double price, String edition, String subject, String issn, int volume, int issue) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Journal title cannot be empty!");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be empty!");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative!");
        }

        Book newJournal = new JournalBuilder(title, author)
                .price(price)
                .edition(edition)
                .journalSubject(subject)
                .issn(issn)
                .volume(volume)
                .issue(issue)
                .build();

        library.newBook(newJournal);
    }

    public void addNewStudyBook(String title, String author, double price, String edition,
                                String subject, String isbn, int grade, String publisher) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty!");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be empty!");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative!");
        }

        Book newStudyBook = new StudyBookBuilder(title, author)
                .price(price)
                .edition(edition)
                .subject(subject)
                .isbn(isbn)
                .grade(grade)
                .publisher(publisher)
                .build();

        library.newBook(newStudyBook);
    }

    public void addNewReader(String name, String address, String phoneNo, ReaderLimit readerLimit) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader name cannot be empty!");
        }
        Reader newReader = new Reader(name, readerLimit);
        library.addReader(newReader);
    }

    public void deleteReader(String readerId) {
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader ID cannot be empty!");
        }

        Reader reader = library.getReader(readerId);
        if (!reader.getBorrowedBooks().isEmpty()) {
            throw new IllegalStateException("Reader has unreturned books!");
        }
        library.deleteReader(readerId);
    }

    public void updateReader(String readerId, String newName, String newAddress,
                             String newPhoneNo, ReaderLimit newReaderLimit) {
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader ID cannot be empty!");
        }

        library.updateReader(readerId, newName, newAddress, newPhoneNo, newReaderLimit);
    }

    public Map<String, Reader> getAllReaders() {
        return library.getReaders();
    }

    public void showReaderHistory(String readerId) {
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader ID cannot be empty!");
        }

        Reader reader = library.getReader(readerId);
        reader.showBook();
    }

    public void lendBook(String bookId, String readerId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty!");
        }
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader ID cannot be empty!");
        }

        library.lendBook(bookId, readerId);
    }

    public void returnBook(String bookId, String readerId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty!");
        }
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader ID cannot be empty!");
        }

        library.takeBackBook(bookId, readerId);
    }

    public void calculateAndCollectFine(String readerId) {
        if (readerId == null || readerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reader ID cannot be empty!");
        }

        Reader reader = library.getReader(readerId);
        double totalFine = 0.0;
        final double DAILY_FINE = 5.0;

        for (Book book : reader.getBorrowedBooks()) {
            if (book.isOverdue()) {
                long overdueDays = book.getDueDate().until(LocalDate.now()).getDays();
                if (overdueDays > 0) {
                    double bookFine = overdueDays * DAILY_FINE;
                    totalFine += bookFine;
                    System.out.printf("Book: %s\nOverdue: %d days\nFine: $%.2f\n\n",
                            book.getTitle(), overdueDays, bookFine);
                }
            }
        }

        if (totalFine > 0) {
            reader.payFine(totalFine);
        } else {
            System.out.println("No fines to collect.");
        }
    }

    public List<Book> getMostReadBooks(int limit) {
        return library.getBooks().values().stream()
                .sorted(Comparator.comparingInt(Book::getBorrowCount).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

public List<Reader> getMostActiveReaders(int limit) {
    // Return empty list or throw exception if not supported
    return new ArrayList<>();
    // Or: throw new UnsupportedOperationException("Not implemented");
}




    public List<Book> getOverdueBooks() {
        return library.getBooks().values().stream()
                .filter(book -> book.getStatus() == BookStatus.BORROWED && book.isOverdue())
                .collect(Collectors.toList());
    }

    public Map<String, Integer> getBookStatistics() {
        Map<String, Book> allBooks = library.getBooks();
        Map<String, Integer> stats = new HashMap<>();

        stats.put("Total Books", allBooks.size());
        stats.put("Available", (int) allBooks.values().stream().filter(b -> b.getStatus() == BookStatus.AVAILABLE).count());
        stats.put("Borrowed", (int) allBooks.values().stream().filter(b -> b.getStatus() == BookStatus.BORROWED).count());
        stats.put("Under Maintenance", (int) allBooks.values().stream().filter(b -> b.getStatus() == BookStatus.MAINTENANCE).count());

        return stats;
    }

    public void addNewStudent(String name, String department, int year) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Student name cannot be empty!");
        if (department == null || department.trim().isEmpty()) throw new IllegalArgumentException("Department cannot be empty!");
        if (year < 1 || year > 4) throw new IllegalArgumentException("Year must be between 1 and 4!");

        String studentId = generateStudentNumber();
        Student student = new StudentBuilder().setName(name).setStudentId(studentId).setDepartment(department).setYear(year).build();
        library.addReader(student);
        System.out.println("Student registered successfully. ID: " + studentId);
    }

    public void addNewFaculty(String name, String department, String title) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Faculty name cannot be empty!");
        if (department == null || department.trim().isEmpty()) throw new IllegalArgumentException("Department cannot be empty!");
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title cannot be empty!");

        String facultyId = generateFacultyId();
        Faculty faculty = new FacultyBuilder().setName(name).setFacultyId(facultyId).setDepartment(department).setTitle(title).build();
        library.addReader(faculty);
        System.out.println("Faculty registered successfully. ID: " + facultyId);
    }

    public List<Student> getAllStudents() {
        return library.getReaders().values().stream()
                .filter(r -> r instanceof Student)
                .map(r -> (Student) r)
                .collect(Collectors.toList());
    }

    public List<Faculty> getAllFaculty() {
        return library.getReaders().values().stream()
                .filter(r -> r instanceof Faculty)
                .map(r -> (Faculty) r)
                .collect(Collectors.toList());
    }

    public void updateStudent(String studentId, String newName, String newDepartment, int newYear) {
        Reader reader = library.getReader(studentId);
        if (!(reader instanceof Student))
            throw new IllegalArgumentException("Reader is not a student!");

        Student student = (Student) reader;
        student.setName(newName);
        student.setDepartment(newDepartment);
        student.setYear(newYear);
    }

    public void updateFaculty(String facultyId, String newName, String newDepartment, String newTitle) {
        Reader reader = library.getReader(facultyId);
        if (!(reader instanceof Faculty))
            throw new IllegalArgumentException("Reader is not a faculty member!");

        Faculty faculty = (Faculty) reader;
        faculty.setName(newName);
        faculty.setDepartment(newDepartment);
        faculty.setTitle(newTitle);
    }

    public void deleteStudent(String studentId) {
        Reader reader = library.getReader(studentId);
        if (!(reader instanceof Student))
            throw new IllegalArgumentException("Reader is not a student!");
        library.deleteReader(studentId);
    }

    public void deleteFaculty(String facultyId) {
        Reader reader = library.getReader(facultyId);
        if (!(reader instanceof Faculty))
            throw new IllegalArgumentException("Reader is not a faculty member!");
        library.deleteReader(facultyId);
    }

    public List<Student> getStudentsByDepartment(String department) {
        return getAllStudents().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    private String generateFacultyId() {
        return "FAC-" + String.format("%03d", getAllFaculty().size() + 1);
    }

    private String generateStudentNumber() {
        return "STD-" + String.format("%03d", getAllStudents().size() + 1);
    }

    public List<Book> searchBooks(int searchType, String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty())
            throw new IllegalArgumentException("Search term cannot be empty!");

        return library.getBooks().values().stream().filter(book -> {
            boolean match = false;
            switch (searchType) {
                case 1:
                    match = book.getAuthor().toLowerCase().contains(searchTerm.toLowerCase());
                    break;
                case 2:
                    match = book.getTitle().toLowerCase().contains(searchTerm.toLowerCase());
                    break;
                default:
                    throw new IllegalArgumentException("Invalid search type!");
            }
            return match;
        }).collect(Collectors.toList());
    }

    private static class faculty {
        public faculty() {
        }
    }
}

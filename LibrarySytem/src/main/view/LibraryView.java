package main.view;

import main.controller.LibraryController;
import main.model.book.Book;
import main.model.book.enums.BookStatus;
import main.model.person.Faculty;
import main.model.person.Reader;
import main.model.person.Student;
import main.model.person.enums.ReaderLimit;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class LibraryView {
    private final LibraryController controller;
    private final Scanner scanner;

    public LibraryView(LibraryController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("=== BOOK OPERATIONS ===");
        System.out.println("1. Show All Books");
        System.out.println("2. Show Available Books");
        System.out.println("3. Add New Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Update Book Information");
        System.out.println("6. Update Book Status");
        System.out.println("7. Add Journal");
        System.out.println("8. Add Study Book");

        System.out.println("\n=== MEMBER OPERATIONS ===");
        System.out.println("9. Add New Reader");
        System.out.println("10. Delete Reader");
        System.out.println("11. Update Reader Information");
        System.out.println("12. Show All Readers");
        System.out.println("13. View Reader History");

        System.out.println("\n=== LENDING OPERATIONS ===");
        System.out.println("14. Lend Book");
        System.out.println("15. Return Book");
        System.out.println("16. Calculate and Collect Fine");

        System.out.println("\n=== REPORTING ===");
        System.out.println("17. Most Read Books");
        System.out.println("18. Most Active Readers");
        System.out.println("19. Overdue Books");
        System.out.println("20. Book Statistics");

        System.out.println("\n=== STUDENT AND FACULTY OPERATIONS ===");
        System.out.println("21. New Student Registration");
        System.out.println("22. New Faculty Registration");
        System.out.println("23. List All Students");
        System.out.println("24. List All Faculty");
        System.out.println("25. Update Student Information");
        System.out.println("26. Update Faculty Information");
        System.out.println("27. Delete Student");
        System.out.println("28. Delete Faculty");
        System.out.println("29. List Students by Department");
        System.out.println("30. Search Books");

        System.out.println("\n0. EXIT");
        System.out.print("\nEnter your choice: ");
    }

    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void showAllBooks() {
        System.out.println("\n=== All Books in Library ===");
        Map<String, Book> books = controller.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found in the library.");
            return;
        }

        books.forEach((id, book) -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + id);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Status: " + book.getStatus().getDisplayName());
        });
        System.out.println("------------------------");
    }

    public void showAvailableBooks() {
        System.out.println("\n=== Available Books ===");
        Set<Book> availableBooks = controller.getAvailableBooks();

        if (availableBooks.isEmpty()) {
            System.out.println("No books available for lending.");
        }
        availableBooks.forEach(book -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + book.getBookID());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
        });
        System.out.println("------------------------");
    }

    public void handleNewBook() {
        System.out.println("\n=== Add New Book ===");

        System.out.println("Enter book title: ");
        String title = scanner.nextLine();

        System.out.println("Enter author name: ");
        String author = scanner.nextLine();

        System.out.println("Enter price: ");
        double price = 0.0;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format (e.g. 25.50)");
        }

        System.out.println("Enter edition information: ");
        String edition = scanner.nextLine();

        try {
            controller.addNewBook(title, author, price, edition);
            System.out.println("\nBook added successfully");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleDeleteBook() {
        System.out.println("\n=== Delete Book ===");
        Map<String, Book> books = controller.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available to delete in the library.");
            return;
        }

        System.out.println("\nAvailable books:");
        books.forEach((id, book) -> {
            System.out.println("------------------------");
            System.out.println("ID: " + id);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Status: " + book.getStatus().getDisplayName());
        });

        System.out.print("\nEnter the ID of the book you want to delete: ");
        String bookId = scanner.nextLine();

        System.out.print("Are you sure you want to delete this book? (Y/N): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("Y")) {
            try {
                controller.deleteBook(bookId);
                System.out.println("Book deleted successfully!");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Book deletion cancelled.");
        }
    }

    public void handleUpdateBook() {
        System.out.println("\n=== Update Book Information ===");
        Map<String, Book> books = controller.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available to update in the library.");
            return;
        }

        System.out.println("\nAvailable books:");
        books.forEach((id, book) -> {
            System.out.println("------------------------");
            System.out.println("ID: " + id);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Status: " + book.getStatus().getDisplayName());
        });

        System.out.print("\nEnter the ID of the book you want to update: ");
        String bookId = scanner.nextLine();

        try {
            Book existingBook = controller.getAllBooks().get(bookId);
            if (existingBook == null) {
                System.out.println("Error: Book with specified ID not found!");
                return;
            }

            System.out.println("\nCurrent information:");
            System.out.println("Title: " + existingBook.getTitle());
            System.out.println("Author: " + existingBook.getAuthor());

            System.out.print("\nEnter new title (leave empty to keep current): ");
            String newTitle = scanner.nextLine();
            newTitle = newTitle.trim().isEmpty() ? existingBook.getTitle() : newTitle;

            System.out.print("Enter new author (leave empty to keep current): ");
            String newAuthor = scanner.nextLine();
            newAuthor = newAuthor.trim().isEmpty() ? existingBook.getAuthor() : newAuthor;

            System.out.print("Enter new price (enter -1 to keep current): ");
            double newPrice = Double.parseDouble(scanner.nextLine());
            newPrice = newPrice < 0 ? existingBook.getPrice() : newPrice;

            System.out.print("Enter new edition information (leave empty to keep current): ");
            String newEdition = scanner.nextLine();
            newEdition = newEdition.trim().isEmpty() ? existingBook.getEdition() : newEdition;

            controller.updateBook(bookId, newTitle, newAuthor, newPrice, newEdition);
            System.out.println("\nBook information updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid price format!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleUpdateBookStatus() {
        System.out.println("\n=== Update Book Status ===");
        Map<String, Book> books = controller.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found in the library.");
            return;
        }

        System.out.println("\nAvailable books:");
        books.forEach((id, book) -> {
            System.out.println("------------------------");
            System.out.println("ID: " + id);
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Current Status: " + book.getStatus().getDisplayName());
        });

        System.out.print("\nEnter the ID of the book to update status: ");
        String bookId = scanner.nextLine();

        System.out.println("\nSelect new status:");
        System.out.println("1. AVAILABLE");
        System.out.println("2. MAINTENANCE");
        System.out.println("3. LOST");
        System.out.print("Your choice (1-3): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            BookStatus newStatus;

switch (choice) {
    case 1:
        newStatus = BookStatus.AVAILABLE;
        break;
    case 2:
        newStatus = BookStatus.MAINTENANCE;
        break;
    case 3:
        newStatus = BookStatus.LOST;
        break;
    default:
        throw new IllegalArgumentException("Invalid status selection!");
}

controller.updateBookStatus(bookId, newStatus);

            System.out.println("Book status updated successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid selection!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleNewJournal() {
        System.out.println("\n=== Add New Journal ===");

        System.out.println("Enter journal title: ");
        String title = scanner.nextLine();

        System.out.println("Enter author/editor name: ");
        String author = scanner.nextLine();

        System.out.println("Enter price: ");
        double price = 0.0;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format (e.g. 25.50)");
            return;
        }

        System.out.println("Enter edition information: ");
        String edition = scanner.nextLine();

        System.out.println("Enter journal subject: ");
        String subject = scanner.nextLine();

        System.out.println("Enter ISSN number (XXXX-XXXX format): ");
        String issn = scanner.nextLine();

        System.out.println("Enter volume number: ");
        int volume;
        try {
            volume = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid volume number!");
            return;
        }

        System.out.println("Enter issue number: ");
        int issue;
        try {
            issue = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid issue number!");
            return;
        }

        try {
            controller.addNewJournal(title, author, price, edition, subject, issn, volume, issue);
            System.out.println("\nJournal added successfully");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleNewStudyBook() {
        System.out.println("\n=== Add New Study Book ===");

        System.out.println("Enter book title: ");
        String title = scanner.nextLine();

        System.out.println("Enter author name: ");
        String author = scanner.nextLine();

        System.out.println("Enter price: ");
        double price = 0.0;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format (e.g. 25.50)");
            return;
        }

        System.out.println("Enter edition information: ");
        String edition = scanner.nextLine();

        System.out.println("Enter subject/course name: ");
        String subject = scanner.nextLine();

        System.out.println("Enter ISBN number (XXX-XXXXXXXXXX format): ");
        String isbn = scanner.nextLine();

        System.out.println("Enter grade level (1-12): ");
        int grade;
        try {
            grade = Integer.parseInt(scanner.nextLine());
            if (grade < 1 || grade > 12) {
                System.out.println("Grade level must be between 1-12!");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid grade level!");
            return;
        }

        System.out.println("Enter publisher name: ");
        String publisher = scanner.nextLine();

        try {
            controller.addNewStudyBook(title, author, price, edition, subject, isbn, grade, publisher);
            System.out.println("\nStudy book added successfully");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleNewReader() {
        System.out.println("\n=== Add New Reader ===");

        System.out.println("Enter reader name: ");
        String name = scanner.nextLine();

        System.out.println("Enter address: ");
        String address = scanner.nextLine();

        System.out.println("Enter phone number (XXX-XXXX format): ");
        String phoneNo = scanner.nextLine();

        System.out.println("\nSelect reader type:");
        System.out.println("1. STANDARD (3 book limit)");
        System.out.println("2. PREMIUM (5 book limit)");
        System.out.println("3. VIP (10 book limit)");
        System.out.print("Your choice (1-3): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
ReaderLimit readerLimit;

switch (choice) {
    case 1:
        readerLimit = ReaderLimit.STANDART;
        break;
    case 2:
        readerLimit = ReaderLimit.RESTRICTED;
        break;
    case 3:
        readerLimit = ReaderLimit.VIP;
        break;
    default:
        throw new IllegalArgumentException("Invalid reader type selection!");
}

controller.addNewReader(name, address, phoneNo, readerLimit);

            System.out.println("Reader added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid selection!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleShowAllReaders() {
        System.out.println("\n=== All Readers ===");
        Map<String, Reader> readers = controller.getAllReaders();

        if (readers.isEmpty()) {
            System.out.println("No registered readers found.");
            return;
        }

        readers.forEach((id, reader) -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + id);
            System.out.println("Name: " + reader.getName());
            System.out.println("Membership Type: " + reader.getReaderLimit());
            System.out.println("Current Book Count: " + reader.getBorrowedBooks().size());
            System.out.println("Remaining Book Limit: " + reader.getRemainingBookLimit());
        });
        System.out.println("------------------------");
    }

    public void handleDeleteReader() {
        System.out.println("\n=== Delete Reader ===");
        Map<String, Reader> readers = controller.getAllReaders();

        if (readers.isEmpty()) {
            System.out.println("No readers available to delete.");
            return;
        }

        handleShowAllReaders();

        System.out.print("\nEnter the ID of the reader you want to delete: ");
        String readerId = scanner.nextLine();

        System.out.print("Are you sure you want to delete this reader? (Y/N): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("Y")) {
            try {
                controller.deleteReader(readerId);
                System.out.println("Reader deleted successfully!");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Reader deletion cancelled.");
        }
    }

    public void handleUpdateReader() {
        System.out.println("\n=== Update Reader Information ===");
        Map<String, Reader> readers = controller.getAllReaders();

        if (readers.isEmpty()) {
            System.out.println("No readers available to update.");
            return;
        }

        handleShowAllReaders();

        System.out.print("\nEnter the ID of the reader you want to update: ");
        String readerId = scanner.nextLine();

        try {
            Reader existingReader = controller.getAllReaders().get(readerId);
            if (existingReader == null) {
                System.out.println("Error: Reader with specified ID not found!");
                return;
            }

            System.out.println("\nCurrent information:");
            System.out.println("Name: " + existingReader.getName());

            System.out.print("\nEnter new name (leave empty to keep current): ");
            String newName = scanner.nextLine();
            newName = newName.trim().isEmpty() ? existingReader.getName() : newName;

            System.out.print("Enter new address: ");
            String newAddress = scanner.nextLine();

            System.out.print("Enter new phone number (XXX-XXXX): ");
            String newPhoneNo = scanner.nextLine();

            System.out.println("\nSelect new reader type:");
            System.out.println("1. STANDARD (3 books)");
            System.out.println("2. PREMIUM (5 books)");
            System.out.println("3. VIP (10 books)");
            System.out.print("Your choice (1-3): ");

            int choice = Integer.parseInt(scanner.nextLine());
            ReaderLimit newReaderLimit;
switch (choice) {
    case 1:
        newReaderLimit = ReaderLimit.STANDART;
        break;
    case 2:
        newReaderLimit = ReaderLimit.RESTRICTED;
        break;
    case 3:
        newReaderLimit = ReaderLimit.VIP;
        break;
    default:
        throw new IllegalArgumentException("Invalid reader type!");
}

            controller.updateReader(readerId, newName, newAddress, newPhoneNo, newReaderLimit);
            System.out.println("\nReader information updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid selection!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleShowReaderHistory() {
        System.out.println("\n=== Reader History ===");
        Map<String, Reader> readers = controller.getAllReaders();

        if (readers.isEmpty()) {
            System.out.println("No registered readers found.");
            return;
        }

        handleShowAllReaders();

        System.out.print("\nEnter the ID of the reader whose history you want to view: ");
        String readerId = scanner.nextLine();

        try {
            controller.showReaderHistory(readerId);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleReturnBook() {
        System.out.println("\n=== Return Book ===");

        handleShowAllReaders();

        System.out.print("\nEnter the ID of the reader returning the book: ");
        String readerId = scanner.nextLine();

        try {
            Reader reader = controller.getAllReaders().get(readerId);
            if (reader == null) {
                System.out.println("Error: Reader not found!");
                return;
            }

            Set<Book> borrowedBooks = reader.getBorrowedBooks();
            if (borrowedBooks.isEmpty()) {
                System.out.println("This reader has no books to return!");
                return;
            }

            System.out.println("\nReader's borrowed books:");
            borrowedBooks.forEach(book -> {
                System.out.println("------------------------");
                System.out.println("ID: " + book.getBookID());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
            });

            System.out.print("\nEnter the ID of the book to return: ");
            String bookId = scanner.nextLine();

            controller.returnBook(bookId, readerId);
            System.out.println("Book returned successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleCalculateFine() {
        System.out.println("\n=== Calculate and Collect Fine ===");

        handleShowAllReaders();

        System.out.print("\nEnter the ID of the reader to calculate fine: ");
        String readerId = scanner.nextLine();

        try {
            if (!readerId.startsWith("K")) {
                readerId = "K" + String.format("%03d", Integer.parseInt(readerId));
            }
            controller.calculateAndCollectFine(readerId);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format! Please enter only numbers (e.g. 001)");
        }
    }

    public void handleLendBook() {
        System.out.println("\n=== Lend Book ===");

        showAvailableBooks();

        if (controller.getAvailableBooks().isEmpty()) {
            return;
        }

        System.out.print("\nEnter the ID of the book to lend: ");
        String bookId = scanner.nextLine();

        handleShowAllReaders();

        System.out.print("\nEnter the ID of the reader taking the book: ");
        String readerId = scanner.nextLine();

        try {
            controller.lendBook(bookId, readerId);
            System.out.println("Book lent successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleMostReadBooks() {
        System.out.println("\n=== Most Read Books ===");
        List<Book> mostReadBooks = controller.getMostReadBooks(5);

        if (mostReadBooks.isEmpty()) {
            System.out.println("No books have been borrowed yet.");
            return;
        }

        mostReadBooks.forEach(book -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + book.getBookID());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Borrow Count: " + book.getBorrowCount());
        });
    }

    public void handleMostActiveReaders() {
        System.out.println("\n=== Most Active Readers ===");
        List<Reader> activeReaders = controller.getMostActiveReaders(5);

        if (activeReaders.isEmpty()) {
            System.out.println("No active readers found yet.");
            return;
        }

        activeReaders.forEach(reader -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + reader.getReaderId());
            System.out.println("Name: " + reader.getName());
            System.out.println("Borrowed Books Count: " + reader.getBorrowedBooks().size());
        });
    }

    public void handleOverdueBooks() {
        System.out.println("\n=== Overdue Books ===");
        List<Book> overdueBooks = controller.getOverdueBooks();

        if (overdueBooks.isEmpty()) {
            System.out.println("No overdue books found.");
            return;
        }

        overdueBooks.forEach(book -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + book.getBookID());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Status: " + book.getStatus().getDisplayName());
        });
    }

    public void handleBookStatistics() {
        System.out.println("\n=== Book Statistics ===");
        Map<String, Integer> stats = controller.getBookStatistics();

        System.out.println("\n------------------------");
        stats.forEach((key, value) ->
                System.out.println(key + ": " + value)
        );
        System.out.println("------------------------");
    }

    public void handleNewStudentRegistration() {
        System.out.println("\n=== New Student Registration ===");

        System.out.println("Enter student name: ");
        String name = scanner.nextLine();

        System.out.println("Enter department name: ");
        String department = scanner.nextLine();

        System.out.println("Enter grade (1-4): ");
        int year;
        try {
            year = Integer.parseInt(scanner.nextLine());
            if (year < 1 || year > 4) {
                System.out.println("Grade must be between 1-4!");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid grade number!");
            return;
        }

        try {
            controller.addNewStudent(name, department, year);
            System.out.println("\nStudent registered successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleNewFacultyRegistration() {
        System.out.println("\n=== New Faculty Registration ===");

        System.out.println("Enter faculty name: ");
        String name = scanner.nextLine();

        System.out.println("Enter department name: ");
        String department = scanner.nextLine();

        System.out.println("Enter title (Dr., Assoc. Prof. Dr., Prof. Dr.): ");
        String title = scanner.nextLine();

        try {
            controller.addNewFaculty(name, department, title);
            System.out.println("\nFaculty member registered successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showAllStudents() {
        System.out.println("\n=== All Students ===");
        List<Student> students = controller.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No registered students found.");
            return;
        }

        students.forEach(student -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + student.getReaderId());
            System.out.println("Name: " + student.getName());
            System.out.println("Student No: " + student.getStudentId());
            System.out.println("Department: " + student.getDepartment());
            System.out.println("Grade: " + student.getYear());
            System.out.println("Current Book Count: " + student.getBorrowedBooks().size());
        });
    }

    public void showAllFaculty() {
        System.out.println("\n=== All Faculty Members ===");
        List<Faculty> facultyList = controller.getAllFaculty();

        if (facultyList.isEmpty()) {
            System.out.println("No registered faculty members found.");
            return;
        }

        facultyList.forEach(faculty -> {
            System.out.println("\n------------------------");
            System.out.println("ID: " + faculty.getReaderId());
            System.out.println("Title: " + faculty.getTitle());
            System.out.println("Name: " + faculty.getName());
            System.out.println("Faculty ID: " + faculty.getFacultyId());
            System.out.println("Department: " + faculty.getDepartment());
            System.out.println("Current Book Count: " + faculty.getBorrowedBooks().size());
        });
    }

    public void handleUpdateStudent() {
        System.out.println("\n=== Update Student Information ===");

        showAllStudents();

        System.out.print("\nEnter the ID of the student to update: ");
        String studentId = scanner.nextLine();

        try {
            Student student = (Student) controller.getAllReaders().get(studentId);
            if (student == null || !(student instanceof Student)) {
                System.out.println("Invalid student ID!");
                return;
            }

            System.out.println("\nCurrent Information:");
            System.out.println("Name: " + student.getName());
            System.out.println("Department: " + student.getDepartment());
            System.out.println("Grade: " + student.getYear());

            System.out.print("\nEnter new name (leave empty to keep current): ");
            String newName = scanner.nextLine();
            newName = newName.trim().isEmpty() ? student.getName() : newName;

            System.out.print("Enter new department (leave empty to keep current): ");
            String newDepartment = scanner.nextLine();
            newDepartment = newDepartment.trim().isEmpty() ? student.getDepartment() : newDepartment;

            System.out.print("Enter new grade (enter 0 to keep current): ");
            int newYear = Integer.parseInt(scanner.nextLine());
            newYear = newYear == 0 ? student.getYear() : newYear;

            controller.updateStudent(studentId, newName, newDepartment, newYear);
            System.out.println("\nStudent information updated successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void handleUpdateFaculty() {
    System.out.println("\n=== Update Faculty Information ===");

    showAllFaculty();

    System.out.print("\nEnter the ID of the faculty to update: ");
    String facultyId = scanner.nextLine();

    try {
        Faculty faculty = (Faculty) controller.getAllReaders().get(facultyId);
        if (faculty == null || !(faculty instanceof Faculty)) {
            System.out.println("Invalid faculty ID!");
            return;
        }

        System.out.println("\nCurrent Information:");
        System.out.println("Name: " + faculty.getName());
        System.out.println("Department: " + faculty.getDepartment());
        System.out.println("Title: " + faculty.getTitle());

        System.out.print("\nEnter new name (leave blank to keep current): ");
        String newName = scanner.nextLine();
        newName = newName.trim().isEmpty() ? faculty.getName() : newName;

        System.out.print("Enter new department (leave blank to keep current): ");
        String newDepartment = scanner.nextLine();
        newDepartment = newDepartment.trim().isEmpty() ? faculty.getDepartment() : newDepartment;

        System.out.print("Enter new title (leave blank to keep current): ");
        String newTitle = scanner.nextLine();
        newTitle = newTitle.trim().isEmpty() ? faculty.getTitle() : newTitle;

        controller.updateFaculty(facultyId, newName, newDepartment, newTitle);
        System.out.println("\nFaculty information updated successfully!");
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

public void handleDeleteStudent() {
    System.out.println("\n=== Delete Student ===");

    showAllStudents();

    System.out.print("\nEnter the ID of the student to delete: ");
    String studentId = scanner.nextLine();

    System.out.print("Are you sure you want to delete this student? (Y/N): ");
    String confirmation = scanner.nextLine();

    if (confirmation.equalsIgnoreCase("Y")) {
        try {
            controller.deleteStudent(studentId);
            System.out.println("Student deleted successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    } else {
        System.out.println("Deletion cancelled.");
    }
}

public void handleDeleteFaculty() {
    System.out.println("\n=== Delete Faculty ===");

    showAllFaculty();

    System.out.print("\nEnter the ID of the faculty to delete: ");
    String facultyId = scanner.nextLine();

    System.out.print("Are you sure you want to delete this faculty member? (Y/N): ");
    String confirmation = scanner.nextLine();

    if (confirmation.equalsIgnoreCase("Y")) {
        try {
            controller.deleteFaculty(facultyId);
            System.out.println("Faculty deleted successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    } else {
        System.out.println("Deletion cancelled.");
    }
}

public void handleListStudentsByDepartment() {
    System.out.println("\n=== List Students by Department ===");

    System.out.print("Enter department name: ");
    String department = scanner.nextLine();

    try {
        List<Student> students = controller.getStudentsByDepartment(department);

        if (students.isEmpty()) {
            System.out.println("\nNo students found in this department.");
            return;
        }

        System.out.println("\nStudents in " + department + " Department:");
        students.forEach(student -> {
            System.out.println("\n------------------------");
            System.out.println("Student ID: " + student.getStudentId());
            System.out.println("Name: " + student.getName());
            System.out.println("Year: " + student.getYear());
            System.out.println("Books Borrowed: " + student.getBorrowedBooks().size());
        });
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

public void handleSearchBook() {
    System.out.println("\n=== Book Search ===");
    System.out.println("1. Search by Author");
    System.out.println("2. Search by Title");
    System.out.print("Your choice: ");

    try {
        int choice = Integer.parseInt(scanner.nextLine());
        System.out.print("Search term: ");
        String searchTerm = scanner.nextLine().toLowerCase().trim();

        List<Book> results = controller.searchBooks(choice, searchTerm);
        displaySearchResults(results);
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

private void displaySearchResults(List<Book> results) {
    if (results.isEmpty()) {
        System.out.println("\nNo results found!");
        return;
    }

    System.out.println("\n=== Search Results ===");
    results.forEach(book -> {
        System.out.println("\n------------------------");
        System.out.println("Book ID: " + book.getBookID());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Status: " + book.getStatus().getDisplayName());
        System.out.println("Edition: " + book.getEdition());
        System.out.println("Price: ₺" + String.format("%.2f", book.getPrice()));
    });
}
}
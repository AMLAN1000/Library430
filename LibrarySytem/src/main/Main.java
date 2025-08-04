package main;

import main.model.book.enums.DefaultBooks;
import main.model.library.Library;
import main.controller.LibraryController;
import main.view.LibraryView;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        System.out.println("Books available in the library:");
        System.out.println("------------------------");
        for (DefaultBooks defaultBook : DefaultBooks.values()) {
            library.newBook(defaultBook.createBook());
            System.out.println("- " + defaultBook.createBook().getTitle());
        }
        System.out.println("------------------------");

        LibraryController controller = new LibraryController(library);
        LibraryView view = new LibraryView(controller);

        while (true) {
            view.showMenu();
            int choice = view.getChoice();

            if (choice == 0) {
                System.out.println("Thank you for using the Library Management System!");
                break;
            }

           switch (choice) {
    case 1:
        view.showAllBooks();
        break;
    case 2:
        view.showAvailableBooks();
        break;
    case 3:
        view.handleNewBook();
        break;
    case 4:
        view.handleDeleteBook();
        break;
    case 5:
        view.handleUpdateBook();
        break;
    case 6:
        view.handleUpdateBookStatus();
        break;
    case 7:
        view.handleNewJournal();
        break;
    case 8:
        view.handleNewStudyBook();
        break;
    case 9:
        view.handleNewReader();
        break;
    case 10:
        view.handleDeleteReader();
        break;
    case 11:
        view.handleUpdateReader();
        break;
    case 12:
        view.handleShowAllReaders();
        break;
    case 13:
        view.handleShowReaderHistory();
        break;
    case 14:
        view.handleLendBook();
        break;
    case 15:
        view.handleReturnBook();
        break;
    case 16:
        view.handleCalculateFine();
        break;
    case 17:
        view.handleMostReadBooks();
        break;
    case 18:
        view.handleMostActiveReaders();
        break;
    case 19:
        view.handleOverdueBooks();
        break;
    case 20:
        view.handleBookStatistics();
        break;
    case 21:
        view.handleNewStudentRegistration();
        break;
    case 22:
        view.handleNewFacultyRegistration();
        break;
    case 23:
        view.showAllStudents();
        break;
    case 24:
        view.showAllFaculty();
        break;
    case 25:
        view.handleUpdateStudent();
        break;
    case 26:
        view.handleUpdateFaculty();
        break;
    case 27:
        view.handleDeleteStudent();
        break;
    case 28:
        view.handleDeleteFaculty();
        break;
    case 29:
        view.handleListStudentsByDepartment();
        break;
    case 30:
        view.handleSearchBook();
        break;
    default:
        System.out.println("Geçersiz seçim! Lütfen tekrar deneyin.");
        break;
}
        }
    }
}
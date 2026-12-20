package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Library OOP demo ===");

        Book defaultBook = new Book();
        System.out.println("Book from no-argument constructor: ");
        System.out.println(defaultBook.getDescription());

        System.out.print("Enter a book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter the author's name: ");
        String author = scanner.nextLine();
        System.out.print("Enter publication year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter page count: ");
        int pages = Integer.parseInt(scanner.nextLine());

        Book inputBook = new Book(title, author, year, pages, true);
        System.out.println("\nBook before changing its title:");
        System.out.println(inputBook.getDescription());
        System.out.print("Enter a corrected title (press Enter to keep it): ");
        String correctedTitle = scanner.nextLine();
        if (!correctedTitle.trim().isEmpty()) {
            inputBook.setTitle(correctedTitle);
        }
        System.out.println("Book after using the setter:");
        System.out.println(inputBook.getDescription());

        Reader defaultReader = new Reader();
        System.out.println("\nReader from no-argument constructor: "
                + defaultReader.getName());

        Reader reader = new Reader("Sam Lee", 101, "sam@example.com",
                0, 3, true);
        System.out.println("Reader from parameterized constructor: "
                + reader.getName() + ", id " + reader.getReaderId());
        System.out.println("Can this reader borrow a book? " + reader.canBorrow());

        if (reader.borrowBook(inputBook)) {
            System.out.println("\nBook borrowed successfully.");
        } else {
            System.out.println("\nThe book could not be borrowed.");
        }
        System.out.println("Book state: " + inputBook.getDescription());
        System.out.println("Reader's borrowed-book count: "
                + reader.getBorrowedBooks());

        Loan defaultLoan = new Loan();
        System.out.println("\nLoan from no-argument constructor: "
                + defaultLoan.getLoanSummary());

        Loan loan = new Loan(inputBook.getTitle(), reader.getName(),
                20, 0.50, false);
        System.out.println("Loan from parameterized constructor: "
                + loan.getLoanSummary());
        System.out.printf("Current late fee: $%.2f%n", loan.calculateFine());
        loan.extendByDays(2);
        System.out.println("After extending the loan: " + loan.getLoanSummary());
        loan.markReturned();
        System.out.println("After marking it returned: " + loan.getLoanSummary());
        System.out.printf("Fee after return: $%.2f%n", loan.calculateFine());

        if (reader.returnBook(inputBook)) {
            System.out.println("\nBook returned successfully.");
        } else {
            System.out.println("\nThe book could not be returned.");
        }
        System.out.println("Book state after return: " + inputBook.getDescription());
        System.out.println("Reader's borrowed-book count: "
                + reader.getBorrowedBooks());

        Book[] books = {
            inputBook,
            new Book("The Hobbit", "J. R. R. Tolkien", 1937, 310, true),
            new Book("Pride and Prejudice", "Jane Austen", 1813, 432, true)
        };

        System.out.println("\nBooks in the library:");
        for (Book book : books) {
            System.out.println("- " + book.getDescription());
        }

        System.out.println("\nBook objects created: "
                + Book.getTotalBooksCreated());

        scanner.close();
    }
}

package library;

import java.util.List;
import java.util.Scanner;

public class Admin extends User {

    public Admin(String name) {
        super(name);
    }

    public Admin(String name, String email, String phonenumber) {
        super(name, email, phonenumber);
    }

    @Override
    public void menu() {
        System.out.println("\n===== ADMIN MENU =====");
        System.out.println("1. View Books");
        System.out.println("2. Add Book");
        System.out.println("3. Delete Book");
        System.out.println("4. Search Books");
        System.out.println("5. Delete All Data");
        System.out.println("6. View All Orders");
        System.out.println("7. Exit");
        System.out.println("======================");
    }

    public void handleMenu(Scanner sc, Database db) {
        int choice;
        do {
            menu();
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: viewBooks(db);       break;
                case 2: addBook(sc, db);     break;
                case 3: deleteBook(sc, db);  break;
                case 4: searchBooks(sc, db); break;
                case 5: deleteAll(sc, db);   break;
                case 6: viewOrders(db);      break;
                case 7: System.out.println("Logging out..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private void viewBooks(Database db) {
        List<Book> books = db.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n--- Book Catalogue ---");
        books.forEach(System.out::println);
    }

    private void addBook(Scanner sc, Database db) {
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter genre: ");
        String genre = sc.nextLine();
        System.out.print("Enter number of copies: ");
        int copies = sc.nextInt();
        sc.nextLine();
        Book book = new Book(title, author, genre, copies);
        db.addBook(book);
        System.out.println("Book added: " + book);
    }

    private void deleteBook(Scanner sc, Database db) {
        viewBooks(db);
        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (db.deleteBook(id)) {
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book ID not found.");
        }
    }

    private void searchBooks(Scanner sc, Database db) {
        System.out.print("Enter keyword (title / author / genre): ");
        String kw = sc.nextLine();
        List<Book> results = db.searchBooks(kw);
        if (results.isEmpty()) {
            System.out.println("No books found for: " + kw);
        } else {
            results.forEach(System.out::println);
        }
    }

    private void deleteAll(Scanner sc, Database db) {
        System.out.print("Are you sure? This will delete ALL users, books and orders. (yes/no): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("yes")) {
            db.clearAllData();
            System.out.println("All data deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private void viewOrders(Database db) {
        List<Order> orders = db.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.println("\n--- All Orders ---");
        orders.forEach(System.out::println);
    }
}

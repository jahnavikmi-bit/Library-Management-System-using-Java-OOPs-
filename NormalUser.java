package library;

import java.util.List;
import java.util.Scanner;

public class NormalUser extends User {

    public NormalUser(String name) {
        super(name);
    }

    public NormalUser(String name, String email, String phonenumber) {
        super(name, email, phonenumber);
    }

    @Override
    public void menu() {
        System.out.println("\n===== USER MENU =====");
        System.out.println("1. View Books");
        System.out.println("2. Search Books");
        System.out.println("3. Place Order (Borrow Book)");
        System.out.println("4. View My Borrowed Books");
        System.out.println("5. Calculate Fine");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");
        System.out.println("=====================");
    }

    public void handleMenu(Scanner sc, Database db) {
        int choice;
        do {
            menu();
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: viewBooks(db);          break;
                case 2: searchBooks(sc, db);    break;
                case 3: placeOrder(sc, db);     break;
                case 4: viewMyOrders(db);       break;
                case 5: calculateFine(sc, db);  break;
                case 6: returnBook(sc, db);     break;
                case 7: System.out.println("Logging out..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private void viewBooks(Database db) {
        List<Book> books = db.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("\n--- Available Books ---");
        books.stream()
             .filter(Book::isAvailable)
             .forEach(System.out::println);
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

    private void placeOrder(Scanner sc, Database db) {
        viewBooks(db);
        System.out.print("Enter Book ID to borrow: ");
        int id = sc.nextInt();
        sc.nextLine();
        Book book = db.findBookById(id);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Sorry, no copies available right now.");
            return;
        }
        Order order = db.createOrder(this, book);
        if (order != null) {
            System.out.println("Order placed successfully!");
            System.out.println(order);
            System.out.printf("Please return by: %s%n", order.getDueDate());
        }
    }

    private void viewMyOrders(Database db) {
        List<Order> orders = db.getOrdersByUser(this.phonenumber);
        if (orders.isEmpty()) {
            System.out.println("You have no borrow history.");
            return;
        }
        System.out.println("\n--- Your Orders ---");
        orders.forEach(System.out::println);
    }

    private void calculateFine(Scanner sc, Database db) {
        viewMyOrders(db);
        System.out.print("Enter Order ID to calculate fine: ");
        int id = sc.nextInt();
        sc.nextLine();
        Order order = db.findOrderById(id);
        if (order == null || !order.getUserPhone().equals(this.phonenumber)) {
            System.out.println("Order not found.");
            return;
        }
        double fine = order.calculateFine();
        if (fine > 0) {
            System.out.printf("Fine for Order #%d: Rs. %.2f%n", id, fine);
        } else {
            System.out.println("No fine. Book is within the due date.");
        }
    }

    private void returnBook(Scanner sc, Database db) {
        viewMyOrders(db);
        System.out.print("Enter Order ID to return: ");
        int id = sc.nextInt();
        sc.nextLine();
        Order order = db.findOrderById(id);
        if (order == null || !order.getUserPhone().equals(this.phonenumber)) {
            System.out.println("Order not found.");
            return;
        }
        if (order.isReturned()) {
            System.out.println("This book has already been returned.");
            return;
        }
        double fine = order.calculateFine();
        if (fine > 0) {
            System.out.printf("Pending fine: Rs. %.2f. Please pay before returning.%n", fine);
            System.out.print("Confirm payment and return? (yes/no): ");
            if (!sc.nextLine().equalsIgnoreCase("yes")) {
                System.out.println("Return cancelled.");
                return;
            }
        }
        if (db.returnBook(id)) {
            System.out.println("Book returned successfully. Thank you!");
        } else {
            System.out.println("Return failed. Please contact the admin.");
        }
    }
}

package library;

import java.util.Scanner;

public class Main {

    static Scanner s;
    static Database database;

    public static void main(String[] args) {

        database = new Database();
        s = new Scanner(System.in);

        // ── Seed some books so the system is usable from the start ──
        database.addBook(new Book("The Great Gatsby",          "F. Scott Fitzgerald", "Classic",   3));
        database.addBook(new Book("Clean Code",                "Robert C. Martin",    "Tech",      5));
        database.addBook(new Book("To Kill a Mockingbird",     "Harper Lee",          "Fiction",   2));
        database.addBook(new Book("Introduction to Algorithms","Cormen et al.",       "Tech",      4));
        database.addBook(new Book("1984",                      "George Orwell",       "Dystopian", 3));

        // ── Seed a default admin ──
        database.AddUser(new Admin("admin", "admin@lib.com", "0000000000"));

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Welcome to Library Management System  ║");
        System.out.println("╚══════════════════════════════════════╝");

        int num;
        do {
            System.out.println("\n0. Exit");
            System.out.println("1. Login");
            System.out.println("2. Register New User");
            System.out.print("Enter choice: ");
            num = s.nextInt();
            s.nextLine();

            switch (num) {
                case 1: login();   break;
                case 2: newUser(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option.");
            }
        } while (num != 0);

        s.close();
    }

    // ── Login ────────────────────────────────────────────────────────────────────

    private static void login() {
        System.out.print("Enter phone number: ");
        String phonenumber = s.nextLine();
        System.out.print("Enter email: ");
        String email = s.nextLine();

        int n = database.login(phonenumber, email);
        if (n != -1) {
            User user = database.getUser(n);
            System.out.println("\nWelcome back, " + user.getName() + "!");

            // Polymorphic dispatch into the correct handleMenu
            if (user instanceof Admin) {
                ((Admin) user).handleMenu(s, database);
            } else if (user instanceof NormalUser) {
                ((NormalUser) user).handleMenu(s, database);
            }
        } else {
            System.out.println("User not found. Check your credentials.");
        }
    }

    // ── Registration ─────────────────────────────────────────────────────────────

    private static void newUser() {
        System.out.print("Enter name: ");
        String name = s.nextLine();
        System.out.print("Enter phone number: ");
        String phonenumber = s.nextLine();
        System.out.print("Enter email: ");
        String email = s.nextLine();

        System.out.println("Register as:");
        System.out.println("1. Admin");
        System.out.println("2. Normal User");
        System.out.print("Choice: ");
        int n2 = s.nextInt();
        s.nextLine();

        User user;
        if (n2 == 1) {
            user = new Admin(name, email, phonenumber);
        } else {
            user = new NormalUser(name, email, phonenumber);
        }

        database.AddUser(user);
        System.out.println("Registration successful! You can now log in.");
    }
}

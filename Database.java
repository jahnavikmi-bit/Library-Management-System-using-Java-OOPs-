package library;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Database {

    ArrayList<User> users      = new ArrayList<>();
    ArrayList<String> usernames = new ArrayList<>();
    ArrayList<Book> books      = new ArrayList<>();
    ArrayList<Order> orders    = new ArrayList<>();

    // ─── User Management ────────────────────────────────────────────────────────

    public void AddUser(User s) {
        users.add(s);
        usernames.add(s.getName());
    }

    public int login(String phonenumber, String email) {
        for (User s : users) {
            if (s.getPhoneNumber().equals(phonenumber) && s.getEmail().equals(email)) {
                return users.indexOf(s);
            }
        }
        return -1;
    }

    public User getUser(int n) {
        return users.get(n);
    }

    // ─── Book Management ─────────────────────────────────────────────────────────

    public void addBook(Book b) {
        books.add(b);
    }

    public boolean deleteBook(int id) {
        return books.removeIf(b -> b.getId() == id);
    }

    public void clearAllData() {
        books.clear();
        orders.clear();
        users.clear();
        usernames.clear();
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book findBookById(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public List<Book> searchBooks(String keyword) {
        String kw = keyword.toLowerCase();
        return books.stream()
            .filter(b -> b.getTitle().toLowerCase().contains(kw)
                      || b.getAuthor().toLowerCase().contains(kw)
                      || b.getGenre().toLowerCase().contains(kw))
            .collect(Collectors.toList());
    }

    // ─── Order Management ────────────────────────────────────────────────────────

    public Order createOrder(User user, Book book) {
        if (!book.borrowCopy()) return null;
        Order order = new Order(user.getName(), user.getPhoneNumber(), book);
        orders.add(order);
        return order;
    }

    public boolean returnBook(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId && !o.isReturned()) {
                o.markReturned();
                o.getBook().returnCopy();
                return true;
            }
        }
        return false;
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public List<Order> getOrdersByUser(String phonenumber) {
        return orders.stream()
            .filter(o -> o.getUserPhone().equals(phonenumber))
            .collect(Collectors.toList());
    }

    public Order findOrderById(int id) {
        return orders.stream().filter(o -> o.getOrderId() == id).findFirst().orElse(null);
    }
}

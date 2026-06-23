package library;

import java.time.LocalDate;

public class Order {

    private static int orderCounter = 1;

    private int orderId;
    private String userName;
    private String userPhone;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;

    // Fine rate: Rs. 5 per day after due date
    public static final double FINE_PER_DAY = 5.0;
    public static final int BORROW_DAYS = 14;

    public Order(String userName, String userPhone, Book book) {
        this.orderId = orderCounter++;
        this.userName = userName;
        this.userPhone = userPhone;
        this.book = book;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(BORROW_DAYS);
        this.returned = false;
    }

    public int getOrderId()       { return orderId; }
    public String getUserName()   { return userName; }
    public String getUserPhone()  { return userPhone; }
    public Book getBook()         { return book; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate()    { return dueDate; }
    public boolean isReturned()   { return returned; }

    public void markReturned() {
        this.returned = true;
        this.returnDate = LocalDate.now();
    }

    public double calculateFine() {
        LocalDate checkDate = returned ? returnDate : LocalDate.now();
        if (checkDate.isAfter(dueDate)) {
            long daysLate = dueDate.until(checkDate).getDays();
            return daysLate * FINE_PER_DAY;
        }
        return 0.0;
    }

    @Override
    public String toString() {
        String status = returned ? "Returned" : (LocalDate.now().isAfter(dueDate) ? "OVERDUE" : "Active");
        return String.format(
            "[Order#%d] User: %-15s | Book: %-25s | Borrowed: %s | Due: %s | Status: %s | Fine: Rs.%.2f",
            orderId, userName, book.getTitle(), borrowDate, dueDate, status, calculateFine()
        );
    }
}

package library;

public class Book {

    private static int idCounter = 1;

    private int id;
    private String title;
    private String author;
    private String genre;
    private int totalCopies;
    private int availableCopies;

    public Book(String title, String author, String genre, int copies) {
        this.id = idCounter++;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    // Getters
    public int getId()              { return id; }
    public String getTitle()        { return title; }
    public String getAuthor()       { return author; }
    public String getGenre()        { return genre; }
    public int getTotalCopies()     { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public boolean isAvailable()    { return availableCopies > 0; }

    // Borrow / Return
    public boolean borrowCopy() {
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }

    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }

    @Override
    public String toString() {
        return String.format(
            "[ID:%d] %-30s | Author: %-20s | Genre: %-15s | Available: %d/%d",
            id, title, author, genre, availableCopies, totalCopies
        );
    }
}


import java.util.ArrayList;

public class Library {

    private String name;
    private int totalBooks;
    private int availableBooks;

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryUser> users = new ArrayList<>();

    public Library(String name, int totalBooks, int availableBooks) {
        this.name = name;
        this.totalBooks = totalBooks;
        this.availableBooks = availableBooks;
    }

    public void addBook(Book book) {
        books.add(book);
        totalBooks++;

        if (book.isAvailable()) {
            availableBooks++;
        }

        System.out.println("Book added successfully!");
    }

    public void registerUser(LibraryUser user) {
        users.add(user);
        System.out.println("User registered successfully!");
    }

    public void displayInfo() {
        System.out.println("Library: " + name);
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Registered Users: " + users.size());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(int totalBooks) {
        this.totalBooks = totalBooks;
    }

    public int getAvailableBooks() {
        return availableBooks;
    }

    public void setAvailableBooks(int availableBooks) {
        this.availableBooks = availableBooks;
    }
}

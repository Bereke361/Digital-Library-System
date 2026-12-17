
public class LibraryUser {
    private String name;
    private int userId;
    private int borrowedBooks;

    public LibraryUser(String name, int userId, int borrowedBooks) {
        this.name = name;
        this.userId = userId;
        this.borrowedBooks = borrowedBooks;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("User ID: " + userId);
        System.out.println("Borrowed Books: " + borrowedBooks);
    }

    public void borrowBook() {
        borrowedBooks++;
    }

    public String getName() {
        return name;
    }

    public int getUserId() {
        return userId;
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }
}

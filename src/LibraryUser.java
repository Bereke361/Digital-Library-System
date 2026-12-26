import java.util.Objects;

public class LibraryUser {
    private final int userId;
    private String name;
    private int borrowedBooks;

    public LibraryUser(int userId, String name, int borrowedBooks) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = borrowedBooks;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    @Override
    public String toString() {
        return "LibraryUser {ID: " + userId
                + ", Name: " + name
                + ", Borrowed books: " + borrowedBooks + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LibraryUser)) return false;
        LibraryUser other = (LibraryUser) obj;
        return userId == other.userId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}

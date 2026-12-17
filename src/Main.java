
public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Harry Potter", "J.K. Rowling", 1997, true);
        Book book2 = new Book("The Hobbit", "J.R.R. Tolkien", 1937, false);

        LibraryUser user1 = new LibraryUser("Alex", 101, 2);
        LibraryUser user2 = new LibraryUser("Dana", 102, 1);

        Library library = new Library("Digital City Library", 250, 80);

        System.out.println("===== DIGITAL LIBRARY SYSTEM =====");

        System.out.println("\n--- BOOKS ---");
        book1.displayInfo();
        book2.displayInfo();

        System.out.println("\n--- USERS ---");
        user1.displayInfo();
        user2.displayInfo();

        System.out.println("\n--- LIBRARY ---");
        library.displayInfo();

        System.out.println("\n--- COMPARISON ---");

        if (book1.getYear() > book2.getYear()) {
            System.out.println(book1.getTitle() + " is newer.");
        } else {
            System.out.println(book2.getTitle() + " is newer.");
        }

        System.out.println("\n--- ADDING BOOKS ---");
        library.addBook(book1);
        library.addBook(book2);

        System.out.println("\n--- REGISTERING USERS ---");
        library.registerUser(user1);
        library.registerUser(user2);

        System.out.println("\n--- BORROWING BOOK ---");
        user1.borrowBook();

        user1.displayInfo();

        System.out.println("\n--- UPDATED LIBRARY ---");
        library.displayInfo();
    }
}

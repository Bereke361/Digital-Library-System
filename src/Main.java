public class Main {
    public static void main(String[] args) {

        Library library = new Library("Digital City Library");

        // Creating books
        Book book1 = new Book(1, "Harry Potter",
                "J.K. Rowling", 1997, true);

        Book book2 = new Book(2, "The Hobbit",
                "J.R.R. Tolkien", 1937, false);

        EBook ebook1 = new EBook(3, "Clean Code",
                "Robert C. Martin", 2008, true, 5.5);

        Book book3 = new Book(4, "The Little Prince",
                "Antoine de Saint-Exupery", 1943, true);

        // Adding items
        library.addItem(book1);
        library.addItem(book2);
        library.addItem(ebook1);
        library.addItem(book3);

        // Registering users
        library.addUser(new LibraryUser(101, "Alex", 2));
        library.addUser(new LibraryUser(102, "Dana", 1));

        System.out.println("===== DIGITAL LIBRARY SYSTEM =====");

        // 1. All items
        System.out.println("\n1. ALL LIBRARY ITEMS");
        library.printAllItems();

        // 2. Filtering
        System.out.println("\n2. AVAILABLE BOOKS");
        for (Book book : library.getAvailableBooks()) {
            System.out.println(book);
        }

        // 3. Searching
        System.out.println("\n3. SEARCHING FOR HARRY");
        for (LibraryItem item : library.searchByTitle("Harry")) {
            System.out.println(item);
        }

        // 4. Sorting
        System.out.println("\n4. BOOKS SORTED BY YEAR");
        for (Book book : library.getBooksSortedByYear()) {
            System.out.println(book.getYear() + " - " + book.getTitle());
        }

        // 5. Users
        System.out.println("\n5. LIBRARY USERS");
        for (LibraryUser user : library.getAllUsers()) {
            System.out.println(user);
        }

        // 6. equals and hashCode
        System.out.println("\n6. EQUALS AND HASH CODE");

        Book sameBook = new Book(1, "Different title",
                "Unknown", 2020, true);

        System.out.println("Are books equal? " + book1.equals(sameBook));
        System.out.println("Book hashCode: " + book1.hashCode());

        // 7. Polymorphism
        System.out.println("\n7. POLYMORPHISM");

        LibraryItem item = ebook1;
        System.out.println(item.getItemType());
        System.out.println(item);

    }
}
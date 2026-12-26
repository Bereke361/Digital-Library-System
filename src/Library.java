import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    private String name;
    private final List<LibraryItem> items;
    private final List<LibraryUser> users;

    public Library(String name) {
        this.name = name;
        this.items = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void addUser(LibraryUser user) {
        users.add(user);
    }

    public List<LibraryItem> getAllItems() {
        return new ArrayList<>(items);
    }

    public List<LibraryUser> getAllUsers() {
        return new ArrayList<>(users);
    }

    // FILTERING
    public List<Book> getAvailableBooks() {
        return items.stream()
                .filter(item -> item instanceof Book)
                .map(item -> (Book) item)
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    // SEARCHING
    public List<LibraryItem> searchByTitle(String keyword) {
        String search = keyword.toLowerCase();

        return items.stream()
                .filter(item -> item.getTitle()
                        .toLowerCase().contains(search))
                .collect(Collectors.toList());
    }

    // SORTING
    public List<Book> getBooksSortedByYear() {
        return items.stream()
                .filter(item -> item instanceof Book)
                .map(item -> (Book) item)
                .sorted(Comparator.comparingInt(Book::getYear))
                .collect(Collectors.toList());
    }

    public void printAllItems() {
        for (LibraryItem item : items) {
            System.out.println(item.getItemType() + ": " + item);
        }
    }
}
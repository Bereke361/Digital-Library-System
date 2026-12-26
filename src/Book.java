public class Book extends LibraryItem {
    private String author;
    private int year;
    private boolean available;

    public Book(int id, String title, String author,
                int year, boolean available) {
        super(id, title);
        this.author = author;
        this.year = year;
        this.available = available;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public String toString() {
        return "Book {" + super.toString()
                + ", Author: " + author
                + ", Year: " + year
                + ", Available: " + available + "}";
    }
}

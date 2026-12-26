public class EBook extends Book {
    private double fileSizeMb;

    public EBook(int id, String title, String author, int year,
                 boolean available, double fileSizeMb) {
        super(id, title, author, year, available);
        this.fileSizeMb = fileSizeMb;
    }

    public double getFileSizeMb() {
        return fileSizeMb;
    }

    public void setFileSizeMb(double fileSizeMb) {
        this.fileSizeMb = fileSizeMb;
    }

    @Override
    public String getItemType() {
        return "E-Book";
    }

    @Override
    public String toString() {
        return "EBook {" + super.toString()
                + ", File size: " + fileSizeMb + " MB}";
    }
}


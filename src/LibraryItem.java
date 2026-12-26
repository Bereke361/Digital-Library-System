
import java.util.Objects;

    public abstract class LibraryItem {
        private final int id;
        private String title;

        public LibraryItem(int id, String title) {
            this.id = id;
            this.title = title;
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public abstract String getItemType();

        @Override
        public String toString() {
            return "ID: " + id + ", Title: " + title;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            LibraryItem other = (LibraryItem) obj;
            return id == other.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), id);
        }
    }

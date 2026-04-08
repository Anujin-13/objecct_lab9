package Lab9;
import java.util.*;

class Book {
    private String title;
    private int year;
    public Book(String title, int year) { this.title = title; this.year = year; }
    public int getYear() { return year; }
    public String toString() { return title + ": " + year; }
}

public class Library {
    private List<Book> books = new ArrayList<>();

    public class BookShelf implements Iterable<Book> {
        private int minYear;
        public BookShelf(int minYear) { this.minYear = minYear; }

        @Override
        public Iterator<Book> iterator() {
            return books.stream()
                        .filter(book -> book.getYear() > minYear)
                        .iterator();
        }
    }
    public void addBook(Book book) {
        books.add(book);
    }
}

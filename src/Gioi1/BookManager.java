package Gioi1;

import java.util.ArrayList;

public class BookManager {
    private ArrayList<Book> books = new ArrayList<>();
    private int autoId = 1;

    public void addBook(Book book) {
        if (isDuplicate(book.getTitle(), book.getAuthor())) {
            System.out.println("Book already exists.");
            return;
        }

        Book newBook = new Book(
                autoId++,
                book.getTitle(),
                book.getAuthor(),
                book.getPublishedYear(),
                book.getPrice()
        );

        books.add(newBook);
        System.out.println("Book added successfully.");
    }

    public void updateBook(int id, Book book) {
        Book existingBook = findBookById(id);

        if (existingBook == null) {
            System.out.println("Book not found.");
            return;
        }

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPublishedYear(book.getPublishedYear());
        existingBook.setPrice(book.getPrice());

        System.out.println("Book updated successfully.");
    }

    public void deleteBook(int id) {
        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        books.remove(book);
        System.out.println("Book deleted successfully.");
    }

    public void findBooksByAuthor(String author) {
        boolean found = false;

        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found by this author.");
        }
    }

    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        System.out.println("===== BOOK LIST =====");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private boolean isDuplicate(String title, String author) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)
                    && book.getAuthor().equalsIgnoreCase(author)) {
                return true;
            }
        }
        return false;
    }

    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}
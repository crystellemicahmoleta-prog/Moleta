import java.util.ArrayList;

class Book {
    private String title;
    private String author;
    private String isbn;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // For display
    public String toString() {
        return "\"" + title + "\" by " + author + " (ISBN: " + isbn + ")";
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book);
    }

    // Remove a book from the library
    public void removeBook(Book book) {
        if (books.remove(book)) {
            System.out.println("Removed: " + book);
        } else {
            System.out.println("Book not found: " + book);
        }
    }

    // Print all books in the library
    public void printBooks() {
        System.out.println("Library collection:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        Library lib = new Library();
        Book b1 = new Book("To Kill a Mockingbird", "Harper Lee", "9780061120084");
        Book b2 = new Book("Pride and Prejudice", "Jane Austen", "9780141439518");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.printBooks();

        lib.removeBook(b1);
        lib.printBooks();
    }
}
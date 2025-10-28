import java.util.ArrayList;

class Book {
    private String title;
    private String author;
    private String isbn;

    // Constructor to initialize Book attributes
    public Book(String title, String author, String isbn){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // toString method for easy printing
    public String toString(){
        return "\"" + title + "\" by " + author + " (ISBN: " + isbn + ")";
    }
}

class BookCollection {
    private ArrayList<Book> books = new ArrayList<>();

    // Method to add a book
    public void addBook(Book book){
        books.add(book);
        System.out.println("Added: " + book);
    }

    // Method to remove a book
    public void removeBook(Book book){
        if(books.remove(book)){
            System.out.println("Removed: " + book);
        } else {
            System.out.println("Book not found: " + book);
        }
    }

    // Method to print all books in the collection
    public void printBooks(){
        System.out.println("Book Collection:");
        for(Book b : books){
            System.out.println(b);
        }
    }

    public static void main(String[] args){
        BookCollection collection = new BookCollection();
        Book b1 = new Book("1984", "George Orwell", "1234567890");
        Book b2 = new Book("The Hobbit", "J.R.R. Tolkien", "0987654321");

        collection.addBook(b1);
        collection.addBook(b2);
        collection.printBooks();

        collection.removeBook(b1);
        collection.printBooks();
    }
}
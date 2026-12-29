package Workshop5;
import java.util.ArrayList;

public class Task11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // Creating Book objects independently
        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Python Programming");
        Book b3 = new Book("Database System");

        // Creating list of existing books
        ArrayList<Book> bookList = new ArrayList<>();

        bookList.add(b1);
        bookList.add(b2);
        bookList.add(b3);

        // Creating Library object
        Library library = new Library(bookList);

        System.out.println("Library Books:");

        library.displayBooks();

        // Removing Library reference
        library = null;
        System.out.println("\nAfter removing Library:");

        // Books still exist independently
        b1.displayBook();
        b2.displayBook();
        b3.displayBook();

	}
}

class Book {
    private String title;

    Book(String title) {
        this.title = title;
    }

    public void displayBook() {
        System.out.println("Book: " + title);
    }
}

class Library {
    private ArrayList<Book> books;

    Library(ArrayList<Book> books) {
        this.books = books;
    }

    public void displayBooks() {
        for (Book b : books) {
            b.displayBook();
        }
    }
}
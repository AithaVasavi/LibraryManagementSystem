package LibrarySystem;

import java.util.ArrayList;
import java.util.List;


public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    
    public void addBook(Book b) { books.add(b); }
    public void addUser(User u) { users.add(u); }

    public Book findBookById(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    public User findUserById(int id) {
        for (User u : users) if (u.getId() == id) return u;
        return null;
    }

   
    public boolean issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("No book found with ID " + bookId);
            return false;
        }
        if (user == null) {
            System.out.println("No user found with ID " + userId);
            return false;
        }
        if (book.isIssued()) {
            System.out.println("Book is already issued to someone else.");
            return false;
        }
        if (!user.canIssueMore()) {
            System.out.println("User has reached the maximum allowed issued books.");
            return false;
        }

        
        book.setIssued(true);
        user.addIssuedBook(book);
        System.out.println("Issued '" + book.getTitle() + "' to " + user.getName());
        return true;
    }

    
    public boolean returnBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println("No book found with ID " + bookId);
            return false;
        }
        if (user == null) {
            System.out.println("No user found with ID " + userId);
            return false;
        }
        if (!book.isIssued()) {
            System.out.println("This book is not marked as issued.");
            return false;
        }
        if (!user.getIssuedBooks().contains(book)) {
            System.out.println(user.getName() + " does not have this book issued.");
            return false;
        }

        
        book.setIssued(false);
        user.removeIssuedBook(book);
        System.out.println(user.getName() + " returned '" + book.getTitle() + "'");
        return true;
    }

    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Library has no books yet.");
            return;
        }
        System.out.println("Books in library:");
        for (Book b : books) System.out.println("  " + b);
    }

    public void listAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No registered users yet.");
            return;
        }
        System.out.println("Registered users:");
        for (User u : users) System.out.println("  " + u);
    }
}

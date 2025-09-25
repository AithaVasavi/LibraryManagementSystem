package LibrarySystem;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    private List<Book> issuedBooks;

    
    private static final int MAX_ISSUED = 3;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public int getId() { 
    	return id; 
    	}
    public String getName() { 
    	return name; 
    	}
    public List<Book> getIssuedBooks() { 
    	return issuedBooks; 
    	}

    public boolean canIssueMore() {
        return issuedBooks.size() < MAX_ISSUED;
    }

    public void addIssuedBook(Book b) {
        if (b != null) issuedBooks.add(b);
    }

    public void removeIssuedBook(Book b) {
        issuedBooks.remove(b);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("USERID=%d,\n NAME='%s',\n ISSUEDBOOKS=[", id, name));
        for (int i = 0; i < issuedBooks.size(); i++) {
            Book b = issuedBooks.get(i);
            sb.append(String.format("%s(%d)", b.getTitle(), b.getId()));
            if (i < issuedBooks.size() - 1) sb.append(", ");
        }
        sb.append("]\n");
        return sb.toString();
    }
}


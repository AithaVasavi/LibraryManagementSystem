package LibrarySystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book(1, "The Alchemist", "Paulo Coelho"));
        lib.addBook(new Book(2, "Clean Code", "Robert C. Martin"));
        lib.addBook(new Book(3, "Effective Java", "Joshua Bloch"));
        lib.addBook(new Book(4, "The Art of Being Alone", "Renuka Gavrani"));
        lib.addBook(new Book(5, "Atomic Habits", "James Clear"));
        lib.addUser(new User(101, "Vasavi"));
        lib.addUser(new User(102, "Yashu"));
        lib.addUser(new User(103, "Rushmi"));
        lib.addUser(new User(104, "Janu"));
        lib.addUser(new User(105, "Vasu"));

        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Select option: ");
            String input = sc.nextLine().trim();
            int option;
            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (option) {
                case 1 -> lib.listAllBooks();
                case 2 -> lib.listAllUsers();
                case 3 -> { 
                    try {
                        System.out.print("Book id: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        lib.addBook(new Book(id, title, author));
                        System.out.println("Book added.");
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid input. Book id must be an integer.");
                    }
                }
                case 4 -> { 
                    try {
                        System.out.print("User id: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        lib.addUser(new User(uid, name));
                        System.out.println("User registered.");
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid input. User id must be an integer.");
                    }
                }
                case 5 -> { 
                    try {
                        System.out.print("Book id to issue: ");
                        int bid = Integer.parseInt(sc.nextLine());
                        System.out.print("User id: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        lib.issueBook(bid, uid);
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid id(s). Must be integers.");
                    }
                }
                case 6 -> { 
                    try {
                        System.out.print("Book id to return: ");
                        int bid = Integer.parseInt(sc.nextLine());
                        System.out.print("User id: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        lib.returnBook(bid, uid);
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid id(s). Must be integers.");
                    }
                }
                case 7 -> {
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                }
                default -> System.out.println("Unknown option. Try again.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Library Menu ---");
        System.out.println("1. List all books");
        System.out.println("2. List all users");
        System.out.println("3. Add a new book");
        System.out.println("4. Register a new user");
        System.out.println("5. Issue a book");
        System.out.println("6. Return a book");
        System.out.println("7. Exit");
    }
}


import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {

    static class Book {
        String id;
        String title;
        String borrower;

        Book(String id, String title, String borrower) {
            this.id = id;
            this.title = title;
            this.borrower = borrower;
        }
    }

    static class Library {
        ArrayList<Book> books = new ArrayList<Book>();

        void borrowBook(Book b) {
            books.add(b);
            System.out.println("Book borrowed" );
        }

        void returnBook(String id) {
            boolean found = false;
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).id.equals(id)) 
                    {
                    System.out.println("Book returned");
                    books.remove(i);
                
                    
                }
            }
            if (!found) {
                System.out.println("Book ID not found!");
            }
        }

        void showBooks() {
            if (books.size() == 0) {
                System.out.println("No books are borrowed.");
            } 
            else 
                {
                System.out.println("Books currently borrowed:");
                for (Book b : books) 
                    {
                    System.out.println("ID: " + b.id );
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n1. Borrow Book  2. Return Book  3. Show Books  4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Book ID: ");
                String id = sc.nextLine();
                System.out.print("Book Title: ");
                String title = sc.nextLine();
                System.out.print("Borrower Name: ");
                String name = sc.nextLine();

                Book b = new Book(id, title, name);
                library.borrowBook(b);

            } 
            else if (choice == 2) 
                {
                System.out.print("Enter Book ID to return: ");
                String id = sc.nextLine();
                library.returnBook(id);

            } 
            else if (choice == 3) {
                library.showBooks();

            } 
            else if (choice == 4) {
                System.out.println("Exit Your Program");
                break;

            } 
            else {
                System.out.println("Invalid choice");
            }
        }
    }
}
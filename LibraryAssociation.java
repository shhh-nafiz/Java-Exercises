
import java.time.LocalDate;

class Books {
    public int bookId;
    public String bookName;
    public String bookAuthor;
    public String yearOfPub;
    public float price;
    public String status;

    public void addNewBooks() {
        System.out.println("New book added.");
    }

    public void deleteBooks() {
        System.out.println("Book deleted.");
    }

    public void displayBookDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + bookAuthor);
        System.out.println("Year: " + yearOfPub);
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }

    public void inquiryBook() {
        System.out.println("Checking book availability...");
    }
}

class Librarian {
    public int id;
    public String name;

    public void searchBook(String name) {
        System.out.println("Searching for: " + name);
    }

    public boolean verifyMember(int id) {
        return id > 0;
    }

    public void orderBooks() {
        System.out.println("Ordering books...");
    }

    public void sellBooks() {
        System.out.println("Selling books...");
    }
}

class Publisher {
    public int id;
    public String name;
    public String address;
    public String phoneNo;

    public void addPub() {
        System.out.println("Publisher added.");
    }

    public void modifyPub() {
        System.out.println("Publisher information modified.");
    }

    public void deletePub() {
        System.out.println("Publisher deleted.");
    }

    public void orderStatus() {
        System.out.println("Checking order status...");
    }
}

class User {
    public int userID;
    public String userName;
    public String userAddress;
    public int phoneNo;

    public void returnBooks() {
        System.out.println("Books returned.");
    }

    public int payFine(LocalDate dt) {
        return 0;
    }

    public void addNewUser() {
        System.out.println("New user added.");
    }

    public void deleteUser() {
        System.out.println("User deleted.");
    }

    public void updateDetails() {
        System.out.println("User details updated.");
    }

    public void bookPurchase() {
        System.out.println("Book purchased.");
    }
}

public class LibraryAssociation{
    public static void main(String[] args) {

        Books b = new Books();
        b.bookId = 101;
        b.bookName = "Java Programming";
        b.bookAuthor = "James Gosling";
        b.yearOfPub = "2024";
        b.price = 500;
        b.status = "Available";

        b.displayBookDetails();

        Librarian l = new Librarian();
        l.searchBook("Java Programming");

        Publisher p = new Publisher();
        p.addPub();

        User u = new User();
        u.bookPurchase();
    }
}

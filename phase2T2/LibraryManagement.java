abstract class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract void performRole();

    void displayDetails() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person {
    Student(String name) {
        super(name);
    }

    void performRole() {
        System.out.println("Student borrows books.");
    }

    void displayDetails() {
        System.out.println("Student: " + getName());
    }
}

class Librarian extends Person {
    Librarian(String name) {
        super(name);
    }

    void performRole() {
        System.out.println("Librarian manages books.");
    }

    void displayDetails() {
        System.out.println("Librarian: " + getName());
    }
}

class Book {
    private String title;
    private boolean issued;

    Book(String title) {
        this.title = title;
        issued = false;
    }

    String getTitle() {
        return title;
    }

    boolean isIssued() {
        return issued;
    }

    void issueBook() {
        issued = true;
    }

    void returnBook() {
        issued = false;
    }
}

class Library {
    Book[] books = new Book[3];

    Library() {
        books[0] = new Book("Java");
        books[1] = new Book("Python");
        books[2] = new Book("C++");
    }

    void displayBooks() {
        for (Book b : books) {
            if (!b.isIssued())
                System.out.println(b.getTitle());
        }
    }

    void issueBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equals(title) && !b.isIssued()) {
                b.issueBook();
                System.out.println(title + " Issued");
                return;
            }
        }
    }

    void returnBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equals(title)) {
                b.returnBook();
                System.out.println(title + " Returned");
                return;
            }
        }
    }

    void searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equals(title)) {
                System.out.println(title + " Found");
                return;
            }
        }
        System.out.println("Book Not Found");
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Student s = new Student("Nimisha");
        Librarian l = new Librarian("Admin");

        s.displayDetails();
        s.performRole();

        l.displayDetails();
        l.performRole();

        Library lib = new Library();

        System.out.println("Available Books:");
        lib.displayBooks();

        lib.issueBook("Java");
        lib.returnBook("Java");
        lib.searchBook("Python");
    }
}
public class Book {
    String title;
    boolean borrowed;
    // String stocks = "The Da Vinci Code";

    // Creates a new Book
    public Book(String bookTitle) {
        // Implement this method
        title = bookTitle;
    }

    // Marks the book as rented
    public void borrowed() {
        // Implement this method
        // if (title.equals(stocks)) {
        // borrowed = false;
        // } else {
        // borrowed = true;
        // }
        borrowed = true;
    }

    // Marks the book as not rented
    public void returned() {
        // Implement this method
        // stocks = "The Da Vinci Code";
        borrowed = false;
    }

    // Returns true if the book is rented, false otherwise
    public boolean isBorrowed() {
        // Implement this method
        return borrowed;
    }

    // Returns the title of the book
    public String getTitle() {
        // Implement this method
        return title;
    }

    public void rented() {
        borrowed();
    }

    public static void main(String[] arguments) {
        // Small test of the Book class
        Book example = new Book("The Da Vinci Code");
        System.out.println("Title (should be The Da Vinci Code): " + example.getTitle());
        System.out.println("Borrowed? (should be false): " + example.isBorrowed());
        example.rented();
        System.out.println("Borrowed? (should be true): " + example.isBorrowed());
        example.returned();
        System.out.println("Borrowed? (should be false): " + example.isBorrowed());
    }
}

// ai优化后版本

// public class Book {
// private String title;
// private boolean borrowed;

// public Book(String title) {
// this.title = title;
// borrowed = false;
// }

// public String getTitle() {
// return title;
// }

// public boolean isBorrowed() {
// return borrowed;
// }

// public void rented() {
// borrowed = true;
// }

// public void returned() {
// borrowed = false;
// }
// }
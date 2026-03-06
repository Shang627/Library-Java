public class Library {
    // Add the missing implementation to this class
    String address;
    Book[] books = new Book[10];
    int i = 0;
    boolean sign;

    public Library(String site) {
        address = site;
    }

    public void addBook(Book book) {
        books[i] = book;
        i++;
    }

    public static void printOpeningHours() {
        System.out.println("Library are open daily from 9am to 5pm.");
    }

    public void printAddress() {
        System.out.println(address);
    }

    public void borrowBook(String bookTitle) {
        boolean sign = false;
        for (int j = 0; j < i; j++) {
            if (books[j].getTitle().equals(bookTitle)) {
                sign = true;
                if (books[j].isBorrowed() == false) {
                    System.out.println("You susccessfully borrowed " + bookTitle);
                    books[j].rented();
                } else {
                    System.out.println("Sorry, this book is already borrowed.");
                }
                break; // 细节优化点1：break语句可以提前结束循环，避免多余的判断
            }
        }
        if (sign == false) {
            System.out.println("Sorry, this book is not in our catalog.");
        }
    }

    public void printAvailableBooks() {
        if (i == 0) {
            System.out.println("No book in catalog");
        } else {
            for (int j = 0; j < i; j++) {
                if (books[j].isBorrowed() == false) {
                    System.out.println(books[j].getTitle());
                }
            }
        }
    }

    public void returnBook(String bookTitle) {
        for (int j = 0; j < i; j++) {
            if (bookTitle.equals(books[j].getTitle())) {
                books[j].returned();
                System.out.println("You successfully returned " + bookTitle);
                break; // 细节优化点2：break语句可以提前结束循环，避免多余的判断
            }
        }
    }

    public static void main(String[] args) {
        // Create two libraries
        Library firstLibrary = new Library("10 Main St.");
        Library secondLibrary = new Library("228 Liberty St.");
        // Add four books to the first library
        firstLibrary.addBook(new Book("The Da Vinci Code"));
        firstLibrary.addBook(new Book("Le Petit Prince"));
        firstLibrary.addBook(new Book("A Tale of Two Cities"));
        firstLibrary.addBook(new Book("The Lord of the Rings"));
        // Print opening hours and the addresses
        System.out.println("Library hours:");
        printOpeningHours();
        System.out.println();
        System.out.println("Library addresses:");
        firstLibrary.printAddress();
        secondLibrary.printAddress();
        System.out.println();
        // Try to borrow The Lords of the Rings from both libraries
        System.out.println("Borrowing The Lord of the Rings:");
        firstLibrary.borrowBook("The Lord of the Rings");
        firstLibrary.borrowBook("The Lord of the Rings");
        secondLibrary.borrowBook("The Lord of the Rings");
        System.out.println();
        // Print the titles of all available books from both libraries
        System.out.println("Books available in the first library:");
        firstLibrary.printAvailableBooks();
        System.out.println();
        System.out.println("Books available in the second library:");
        secondLibrary.printAvailableBooks();
        System.out.println();
        // Return The Lords of the Rings to the first library
        System.out.println("Returning The Lord of the Rings:");
        firstLibrary.returnBook("The Lord of the Rings");
        System.out.println();
        // Print the titles of available from the first library
        System.out.println("Books available in the first library:");
        firstLibrary.printAvailableBooks();
    }
}

// ai优化后版本

// import java.util.ArrayList;
// import java.util.List;

// public class Library {
// private final String address;
// // 🔥 用 ArrayList 代替数组，自动扩容、永不越界
// private final List<Book> books = new ArrayList<>();

// public Library(String site) {
// this.address = site;
// }

// // 添加书籍（自动扩容，随便加多少本都不会炸）
// public void addBook(Book book) {
// if (book == null) return;
// books.add(book);
// }

// public static void printOpeningHours() {
// System.out.println("Libraries are open daily from 9am to 5pm.");
// }

// public void printAddress() {
// System.out.println(address);
// }

// // 借书：更简洁、更安全
// public void borrowBook(String bookTitle) {
// for (Book book : books) {
// if (book.getTitle().equals(bookTitle)) {
// if (!book.isBorrowed()) {
// System.out.println("You successfully borrowed " + bookTitle);
// book.rented();
// } else {
// System.out.println("Sorry, this book is already borrowed.");
// }
// return;
// }
// }
// System.out.println("Sorry, this book is not in our catalog.");
// }

// // 打印可借书籍
// public void printAvailableBooks() {
// if (books.isEmpty()) {
// System.out.println("No book in catalog");
// return;
// }

// boolean hasAvailable = false;
// for (Book book : books) {
// if (!book.isBorrowed()) {
// System.out.println(book.getTitle());
// hasAvailable = true;
// }
// }

// if (!hasAvailable) {
// System.out.println("No available books right now.");
// }
// }

// // 还书
// public void returnBook(String bookTitle) {
// for (Book book : books) {
// if (book.getTitle().equals(bookTitle)) {
// book.returned();
// System.out.println("You successfully returned " + bookTitle);
// return;
// }
// }
// }

// // main 方法完全不变，运行结果一模一样
// public static void main(String[] args) {
// Library firstLibrary = new Library("10 Main St.");
// Library secondLibrary = new Library("228 Liberty St.");

// firstLibrary.addBook(new Book("The Da Vinci Code"));
// firstLibrary.addBook(new Book("Le Petit Prince"));
// firstLibrary.addBook(new Book("A Tale of Two Cities"));
// firstLibrary.addBook(new Book("The Lord of the Rings"));

// System.out.println("Library hours:");
// printOpeningHours();
// System.out.println();

// System.out.println("Library addresses:");
// firstLibrary.printAddress();
// secondLibrary.printAddress();
// System.out.println();

// System.out.println("Borrowing The Lord of the Rings:");
// firstLibrary.borrowBook("The Lord of the Rings");
// firstLibrary.borrowBook("The Lord of the Rings");
// secondLibrary.borrowBook("The Lord of the Rings");
// System.out.println();

// System.out.println("Books available in the first library:");
// firstLibrary.printAvailableBooks();
// System.out.println();

// System.out.println("Books available in the second library:");
// secondLibrary.printAvailableBooks();
// System.out.println();

// System.out.println("Returning The Lord of the Rings:");
// firstLibrary.returnBook("The Lord of the Rings");
// System.out.println();

// System.out.println("Books available in the first library:");
// firstLibrary.printAvailableBooks();
// }
// }
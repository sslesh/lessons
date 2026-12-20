package library;

public class Reader {
    private String name;
    private int readerId;
    private String email;
    private int borrowedBooks;
    private int borrowingLimit;
    private boolean active;

    public Reader() {
        this("New reader", 0, "not-provided@example.com", 0, 3, true);
    }

    public Reader(String name, int readerId, String email,
                  int borrowedBooks, int borrowingLimit, boolean active) {
        this.setName(name);
        this.setReaderId(readerId);
        this.setEmail(email);
        this.setBorrowedBooks(borrowedBooks);
        this.setBorrowingLimit(borrowingLimit);
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Unnamed reader";
        } else {
            this.name = name.trim();
        }
    }

    public int getReaderId() {
        return readerId;
    }

    public void setReaderId(int readerId) {
        this.readerId = Math.max(0, readerId);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            this.email = "not-provided@example.com";
        } else {
            this.email = email.trim();
        }
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks) {
        if (borrowedBooks < 0) {
            this.borrowedBooks = 0;
        } else {
            this.borrowedBooks = borrowedBooks;
        }
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public void setBorrowingLimit(int borrowingLimit) {
        if (borrowingLimit < 1) {
            this.borrowingLimit = 1;
        } else {
            this.borrowingLimit = borrowingLimit;
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean canBorrow() {
        return active && borrowedBooks < borrowingLimit;
    }

    public boolean borrowBook(Book book) {
        if (book == null || !canBorrow() || !book.borrow()) {
            return false;
        }
        this.borrowedBooks++;
        return true;
    }

    public boolean returnBook(Book book) {
        if (book == null || borrowedBooks == 0 || !book.returnBook()) {
            return false;
        }
        this.borrowedBooks--;
        return true;
    }
}

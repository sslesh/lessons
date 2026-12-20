package library;

public class Book {
    private String title;
    private String author;
    private int publicationYear;
    private int pageCount;
    private boolean available;

    private static int totalBooksCreated;

    public Book() {
        this("Unknown title", "Unknown author", 0, 1, true);
    }

    public Book(String title, String author, int publicationYear,
                int pageCount, boolean available) {
        this.setTitle(title);
        this.setAuthor(author);
        this.setPublicationYear(publicationYear);
        this.setPageCount(pageCount);
        this.available = available;
        totalBooksCreated++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = "Untitled";
        } else {
            this.title = title.trim();
        }
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            this.author = "Unknown author";
        } else {
            this.author = author.trim();
        }
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        if (publicationYear < 0) {
            this.publicationYear = 0;
        } else {
            this.publicationYear = publicationYear;
        }
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        if (pageCount < 1) {
            this.pageCount = 1;
        } else {
            this.pageCount = pageCount;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getDescription() {
        String status = available ? "available" : "checked out";
        return "\"" + title + "\" by " + author + " (" + publicationYear
                + "), " + pageCount + " pages, " + status;
    }

    public boolean borrow() {
        if (!available) {
            return false;
        }
        this.available = false;
        return true;
    }

    public boolean returnBook() {
        if (available) {
            return false;
        }
        this.available = true;
        return true;
    }

    public static int getTotalBooksCreated() {
        return totalBooksCreated;
    }
}

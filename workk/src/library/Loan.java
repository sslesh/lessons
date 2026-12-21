package library;

public class Loan {
    private String bookTitle;
    private String borrowerName;
    private int daysBorrowed;
    private double dailyFineRate;
    private boolean returned;

    public Loan() {
        this("No book selected", "No borrower", 0, 0.50, false);
    }

    public Loan(String bookTitle, String borrowerName, int daysBorrowed,
                double dailyFineRate, boolean returned) {
        this.setBookTitle(bookTitle);
        this.setBorrowerName(borrowerName);
        this.setDaysBorrowed(daysBorrowed);
        this.setDailyFineRate(dailyFineRate);
        this.returned = returned;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        if (bookTitle == null || bookTitle.trim().isEmpty()) {
            this.bookTitle = "No book selected";
        } else {
            this.bookTitle = bookTitle.trim();
        }
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        if (borrowerName == null || borrowerName.trim().isEmpty()) {
            this.borrowerName = "No borrower";
        } else {
            this.borrowerName = borrowerName.trim();
        }
    }

    public int getDaysBorrowed() {
        return daysBorrowed;
    }

    public void setDaysBorrowed(int daysBorrowed) {
        this.daysBorrowed = Math.max(0, daysBorrowed);
    }

    public double getDailyFineRate() {
        return dailyFineRate;
    }

    public void setDailyFineRate(double dailyFineRate) {
        if (dailyFineRate < 0) {
            this.dailyFineRate = 0.0;
        } else {
            this.dailyFineRate = dailyFineRate;
        }
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public String getLoanSummary() {
        String status = returned ? "returned" : "active";
        return borrowerName + " borrowed \"" + bookTitle + "\" for "
                + daysBorrowed + " days; loan is " + status + ".";
    }

    public double calculateFine() {
        final int allowedDays = 14;
        if (daysBorrowed <= allowedDays) {
            return 0.0;
        }
        return (daysBorrowed - allowedDays) * dailyFineRate;
    }

    public void extendByDays(int additionalDays) {
        if (!returned && additionalDays > 0) {
            this.daysBorrowed += additionalDays;
        }
    }

    public void markReturned() {
        this.returned = true;
    }
}

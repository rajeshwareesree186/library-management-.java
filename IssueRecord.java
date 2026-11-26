
class IssueRecord {

    private int memberId;
    private int bookId;
    private String bookName;
    private boolean active;

    IssueRecord(int memberId, int bookId, String bookName) {

        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.active = true;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void displayRecord() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Status: " + (active ? "Active" : "Returned"));
    }
}

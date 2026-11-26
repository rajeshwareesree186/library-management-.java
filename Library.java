
import java.util.*;

class Library extends LibraryOperations {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<LibraryMember> members = new ArrayList<>();

    HashMap<Integer, Book> bookMap = new HashMap<>();

    LinkedHashMap<Integer, IssueRecord> issueRecords = new LinkedHashMap<>();

    HashSet<Integer> issuedBookIds = new HashSet<>();

    int nextMemberId = 1001;
    int nextIssueId = 1;

    void registerMember(LibraryMember member) {

        for (LibraryMember m : members) {
            if (m.getMemberId() == member.getMemberId()) {
                System.out.println("Member ID Already Exists!");
                return;
            }
        }

        members.add(member);
        System.out.println("Member Registered Successfully!");
    }

    int generateMemberId() {
        return nextMemberId++;
    }

    void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Available!");
            return;
        }

        for (LibraryMember member : members) {
            member.displayMemberDetails();
        }
    }

    void searchMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                member.displayMemberDetails();
                return;
            }
        }

        System.out.println("Member Not Found!");
    }

    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID Already Exists!");
            return;
        }

        if (book.getAvailableCopies() < 0) {
            System.out.println("Invalid Copies!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        for (Book book : books) {
            System.out.println("-------------------");
            book.displayBook();

            if (book.getAvailableCopies() == 0) {
                System.out.println("Book Currently Unavailable!");
            }
        }

        System.out.println("Total Books: " + books.size());
    }

    void searchBook(int bookId) {

        if (bookMap.containsKey(bookId)) {
            bookMap.get(bookId).displayBook();
        } else {
            System.out.println("Book Not Found!");
        }
    }

    private boolean memberExists(int memberId) {

        for (LibraryMember member : members) {
            if (member.getMemberId() == memberId) {
                return true;
            }
        }

        return false;
    }

    public void issueBook(int bookId, int memberId) {

        if (!memberExists(memberId)) {
            System.out.println("Member Not Found!");
            return;
        }

        if (!bookMap.containsKey(bookId)) {
            System.out.println("Book Not Found!");
            return;
        }

        Book book = bookMap.get(bookId);

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
            memberId, bookId, book.getBookName()
        );

        issueRecords.put(nextIssueId++, record);
        issuedBookIds.add(bookId);

        System.out.println("Book Issued Successfully!");
        System.out.println("Member ID: " + memberId);
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    public void returnBook(int bookId, int memberId) {

        IssueRecord foundRecord = null;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId &&
                record.getMemberId() == memberId &&
                record.isActive()) {

                foundRecord = record;
                break;
            }
        }

        if (foundRecord == null) {
            System.out.println("No Active Issue Record Found!");
            return;
        }

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        foundRecord.setActive(false);

        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId && record.isActive()) {
                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
        System.out.println("Book Name: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    void displayIssuedBooks(boolean activeOnly) {

        if (issueRecords.isEmpty()) {
            System.out.println("No Issue Records Available!");
            return;
        }

        for (IssueRecord record : issueRecords.values()) {

            if (!activeOnly || record.isActive()) {
                System.out.println("-------------------");
                record.displayRecord();
            }
        }
    }

    void generateReport() {

        int totalCopies = 0;
        int activeIssues = 0;

        System.out.println("\n===== LIBRARY REPORT =====");

        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());

        for (Book book : books) {
            totalCopies += book.getAvailableCopies();

            if (book.getAvailableCopies() == 0) {
                System.out.println("Unavailable Book: " + book.getBookName());
            }
        }

        for (IssueRecord record : issueRecords.values()) {
            if (record.isActive()) {
                activeIssues++;
            }
        }

        System.out.println("Active Issue Records: " + activeIssues);
        System.out.println("Total Available Copies: " + totalCopies);
        System.out.println("Unique Issued Book IDs: " + issuedBookIds.size());
    }
}

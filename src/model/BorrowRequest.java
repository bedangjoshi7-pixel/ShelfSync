package model;

public class BorrowRequest {

    private String requestId;
    private String studentId;
    private String studentName;
    private String bookId;
    private String bookTitle;

    public BorrowRequest(String requestId, String studentId,
            String studentName, String bookId, String bookTitle) {

        this.requestId = requestId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }
}
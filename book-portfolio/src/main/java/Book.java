import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String publisher;
    private int price;
    private String description;
    private LocalDateTime createdAt;

    public Book(){}

    public Book(int bookId,String title, String author, String publisher, int price, String description, LocalDateTime createdAt){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = description;
        this.createdAt = createdAt;
    }
    public Book(int bookId,String title, String author, String publisher, int price, String description){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = description;
        
    }

    public Book(int bookId,String title, String author, String publisher, int price, String description,String originalFileName, String savedFileName){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.originalFileName = originalFileName;
        this.savedFileName = savedFileName;
        
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
    
    public Date getCreatedDate(){
        return createdAt == null ? null : Timestamp.valueOf(createdAt);
    }

    private String originalFileName;
    private String savedFileName;

    public String getOriginalFileName() {
        return originalFileName;
    }

    public String getSavedFileName() {
        return savedFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public void setSavedFileName(String savedFileName) {
        this.savedFileName = savedFileName;
    }

    
}

/*import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookList {
    private static final List<Book> BOOKLIST = new ArrayList<>();

    static { 
        BOOKLIST.add(new Book(1, "Happy", "lulu", "HM", 13000, "very happy", LocalDateTime.of(2026,11,20,0,0)));
        BOOKLIST.add(new Book(2, "Sad", "lulu", "HM", 13000, "sad of life", LocalDateTime.of(2026,6,20,0,0)));
        BOOKLIST.add(new Book(3, "Real life", "Jay", "SY", 25000, "your heart", LocalDateTime.of(2025,5,20,0,0)));
        BOOKLIST.add(new Book(4, "Learning fun", "Hoy", "SK", 15000, "lifelong,have fun ", LocalDateTime.of(2025,3,11,0,0)));
        BOOKLIST.add(new Book(5, "Money", "D.O.C", "qwe", 19000, "change the mind",LocalDateTime.of(2026,4,6,0,0)));}

    private BookList(){}

    public static List<Book> findAll(String keyword){
        List<Book> result = new ArrayList<>();
        for(Book b : BOOKLIST){
            if(keyword == null || keyword.isBlank() || b.getTitle().contains(keyword)){
                result.add(b);
            }
            
        }
        return result;
    }

    public static Book findById(int bookId){
        for(Book b : BOOKLIST){
            if(b.getBookId() == bookId){
                return b;
            }
        }
        return null;
    }

    public static void addBook(Book book){
        BOOKLIST.add(book);
    }
    public static int getNextBookId(){
        int maxId = 0;

        for(Book b: BOOKLIST){
            if(b.getBookId() > maxId){
                maxId = b.getBookId();
            }
        }
        return maxId + 1;
    }
}*/

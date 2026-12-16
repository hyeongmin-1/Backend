import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;



public class BookDAO {
    public void insertBook(Book book){
        String sql = "INSERT INTO BOOK_INFO(" 
                    + "BOOK_ID,TITLE,AUTHOR,PUBLISHER,"
                    + "PRICE,DESCRIPTION,CREATED_AT,"
                    + "ORIGINAL_FILENAME,SAVED_FILENAME"
                    + ") VALUES(BOOK_INFO_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)){
                pst.setString(1,book.getTitle());
                pst.setString(2,book.getAuthor());
                pst.setString(3,book.getPublisher());
                pst.setInt(4,book.getPrice());
                pst.setString(5,book.getDescription());
                Timestamp timestamp =  book.getCreatedDate() == null ? new Timestamp(System.currentTimeMillis()) : new Timestamp(book.getCreatedDate().getTime());
                pst.setTimestamp(6, timestamp);
                pst.setString(7,book.getOriginalFileName());
                pst.setString(8,book.getSavedFileName());

                pst.executeUpdate();

            }catch(SQLException e){
                e.printStackTrace();
            }
    }
    public List<Book> findAll(String keyword){
        List<Book> bookList = new ArrayList<>();

        String sql = "SELECT * FROM BOOK_INFO "
                    +"WHERE TITLE LIKE ? "
                    +"ORDER BY BOOK_ID";
        
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)){

                if(keyword == null){
                    keyword = "";
                }
                pst.setString(1,"%" + keyword + "%");
                try(ResultSet rs = pst.executeQuery()){
                    while(rs.next()){
                        Book book = new Book();

                        book.setBookId(rs.getInt("BOOK_ID"));
                        book.setTitle(rs.getString("TITLE"));
                        book.setAuthor(rs.getString("AUTHOR"));
                        book.setPublisher(rs.getString("PUBLISHER"));
                        book.setPrice(rs.getInt("PRICE"));
                        book.setDescription(rs.getString("DESCRIPTION"));
                        Timestamp timestamp = rs.getTimestamp("CREATED_AT");

                        if(timestamp != null){
                            book.setCreatedAt(timestamp.toLocalDateTime());
                        }
                        book.setOriginalFileName(rs.getString("ORIGINAL_FILENAME"));
                        book.setSavedFileName(rs.getString("SAVED_FILENAME"));
                        bookList.add(book);
                    }
                }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return bookList;
    }
    public Book findById(int bookId){
        Book book = null;
        String sql = "SELECT * FROM BOOK_INFO WHERE BOOK_ID = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)){
                pst.setInt(1, bookId);
                try(ResultSet rs = pst.executeQuery()){
                    if(rs.next()){
                        book = new Book();
                        
                        book.setBookId(rs.getInt("BOOK_ID"));
                        book.setTitle(rs.getString("TITLE"));
                        book.setAuthor(rs.getString("AUTHOR"));
                        book.setPublisher(rs.getString("PUBLISHER"));
                        book.setPrice(rs.getInt("PRICE"));
                        book.setDescription(rs.getString("DESCRIPTION"));
                        Timestamp timestamp = rs.getTimestamp("CREATED_AT");
                        if(timestamp != null){
                            book.setCreatedAt(timestamp.toLocalDateTime());
                        }
                        book.setOriginalFileName(rs.getString("ORIGINAL_FILENAME"));
                        book.setSavedFileName(rs.getString("SAVED_FILENAME"));
                    }
                }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return book;
    }
}

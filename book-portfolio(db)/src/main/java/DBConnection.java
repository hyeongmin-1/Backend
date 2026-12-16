import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;

public class DBConnection {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER = "system";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() throws SQLException{
       try{
        Class.forName("oracle.jdbc.OracleDriver");
       }catch(ClassNotFoundException e){
        throw new SQLException("Oracle JDBC 드라이버를 찾을 수 없습니다");
       }
       return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}

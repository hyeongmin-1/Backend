import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/booklist")
public class BookListServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException{
        String keyword = request.getParameter("b");
        BookDAO dao = new BookDAO();
        List<Book> bookList = dao.findAll(keyword);
        //List<Book> BOOKLIST = BookList.findAll(keyword);
        request.setAttribute("booklist", bookList);
        request.getRequestDispatcher("/WEB-INF/views/books/booklist.jsp").forward(request,response);
    }
    
}

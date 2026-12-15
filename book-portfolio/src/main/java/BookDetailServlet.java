import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/detail")
public class BookDetailServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
        String id = request.getParameter("id");

        if(id == null || id.isBlank()){
            response.sendRedirect(request.getContextPath() + "/books/booklist");
            return;
        }

        int bookId;

        try{
            bookId = Integer.parseInt(id);
        }catch(NumberFormatException e){
            response.sendRedirect(request.getContextPath() + "/books/list");
            return ;
        }
        
       //리스트 방식
       //Book book = BookList.findById(bookId);
       BookDAO dao = new BookDAO();
       Book book = dao.findById(bookId);

        if(book == null) {
            request.setAttribute("errorMessage", "해당 도서를 찾을 수 없습니다.");
            request.getRequestDispatcher("/WEB-INF/views/books/bookDetail.jsp").forward(request,response);
            return ;
        }
        request.setAttribute("book", book);
        request.getRequestDispatcher("/WEB-INF/views/books/bookDetail.jsp").forward(request, response);
        
    }
    
}

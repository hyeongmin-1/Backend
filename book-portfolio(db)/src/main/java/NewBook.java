import java.io.IOException;
import java.time.LocalDateTime;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/new")
public class NewBook extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
        request.getRequestDispatcher("/WEB-INF/views/books/bookForm.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
        request.setCharacterEncoding("UTF-8");

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String priceStr = request.getParameter("price");
        String description = request.getParameter("description");
        
        title = (title == null) ? "" : title.trim();
        author = (author == null) ? "" : author.trim();
        publisher = (publisher == null) ? "" : publisher.trim();
        priceStr = (priceStr == null) ? "" : priceStr.trim();
        description = (description == null) ? "" : description.trim();

        String errorMessage = null;
        int price = 0;

        
        if(title.isBlank()){
            errorMessage = "제목을 입력하세요";
        }else if(author.isBlank()){
            errorMessage = "저자를 입력하세요";        
        }else if(priceStr.isBlank()){
            errorMessage = "가격을 입력하세요";
        }else{
            try{
                price = Integer.parseInt(priceStr);
                if(price<0){
                    errorMessage = "0원 이상의 가격을 입력하세요";
                }
            }catch(NumberFormatException e){
                errorMessage = "가격은 정수로 입력하세요";
            }            
        }

        if(errorMessage != null){
            request.setAttribute("errorMessage", errorMessage);            
            request.setAttribute("title", title);
            request.setAttribute("author", author);
            request.setAttribute("publisher", publisher);
            request.setAttribute("price", priceStr);
            request.setAttribute("description", description);
            request.getRequestDispatcher("/WEB-INF/views/books/bookForm.jsp").forward(request, response);   
            return ;
        }
        //리스트 방식
        /*Book book = new Book(
            BookList.getNextBookId(),
            title,
            author,
            publisher,
            price,
            description,
            LocalDateTime.now()
        );*/
        Book book = new Book(
            0,
            title,
            author,
            publisher,
            price,
            description,
            LocalDateTime.now()
        );

        BookDAO dao = new BookDAO();
        dao.insertBook(book);

        response.sendRedirect(request.getContextPath() + "/books/booklist");      

    }
    
}

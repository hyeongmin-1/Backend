import java.io.File;
import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/books/new-cover")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5 * 1024 * 1024, maxRequestSize = 10 * 1024 * 1024)
public class BookCoverCreateServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
        request.getRequestDispatcher("/WEB-INF/views/books/bookCoverForm.jsp").forward(request, response);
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

        Part part = null;      

        try{            
            part = request.getPart("coverImage");
        }catch(IllegalStateException e){            
            errorMessage = "파일은 5MB 이하만 올릴 수 있습니다.";            
        }

        String ext = imageExtension(part);

        if(part == null || part.getSize() == 0){
            errorMessage = "이미지 파일을 선택하세요.";            
        }        
        if(ext == null){
            errorMessage = "PNG,JPG 이미지만 올릴 수 있습니다.";        
        }


        if(errorMessage != null){
            request.setAttribute("errorMessage", errorMessage);            
            request.setAttribute("title", title);
            request.setAttribute("author", author);
            request.setAttribute("publisher", publisher);
            request.setAttribute("price", priceStr);
            request.setAttribute("description", description);            
            request.getRequestDispatcher("/WEB-INF/views/books/bookCoverForm.jsp").forward(request, response);   
            return ;
        }
        String originalFileName = part.getSubmittedFileName();
        String savedFileName = UUID.randomUUID().toString() + "." + ext;
        String uploadPath = getServletContext().getRealPath("/upload/books");

        File uploadDir = new File("C:/upload/books");
        if(!uploadDir.exists()){
            uploadDir.mkdirs();
        }
        part.write(new File(uploadDir, savedFileName).getAbsolutePath());


        Book book = new Book(
            0,
            title,
            author,
            publisher,
            price,
            description,
            originalFileName,
            savedFileName
        );

        BookDAO dao = new BookDAO();
        dao.insertBook(book);

        response.sendRedirect(request.getContextPath() + "/books/booklist");

       
    }
    private String imageExtension(Part part){
        if(part == null || part.getSize() == 0){
            return null;
        }
         
        String fileName = part.getSubmittedFileName();

        if(fileName == null){
            return null;
        }
            
        String lowerName = fileName.toLowerCase();
            
        if(lowerName.endsWith(".png")){
            return "png";
        }else if(lowerName.endsWith(".jpg")){
            return "jpg";
        }

        return null;

        }

}

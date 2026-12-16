import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/image")
public class BookImageSevlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException{
        String filename = request.getParameter("name");         

        if(filename == null || !filename.matches("[0-9a-f\\-]{36}\\.(png|jpg)")){        
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }       

        Path path = Path.of("C:/upload/books",filename);

        if(!Files.exists(path) || !Files.isRegularFile(path)){
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        response.setContentType(filename.endsWith(".png") ? "image/png" : "/image/jpeg");
        
        response.setContentLengthLong(Files.size(path));
        
        Files.copy(path,response.getOutputStream());
    }
    
}

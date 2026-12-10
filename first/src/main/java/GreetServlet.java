import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponseWrapper;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet ("/greet")
public class GreetServlet extends HttpServlet{

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        reply(request,response);
    }

    @Override 
    protected void doPost(jakarta.servlet.http.HttpServletRequest request, HttpServletResponse response) throws IOException{
        request.setCharacterEncoding("UTF-8");
        reply(request,response);
    }
    private void reply(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response) throws IOException{
        String name = request.getParameter("name");
        if (name == null || name.isBlank()){
            name = "손님";
        }
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>Greet</title></head><body>");
        out.println("<h1>" + escape(name) + "님 반갑습니다.</h1>");
        out.println("<p> 요청 메서드: " + request.getMethod() + "</p>");
        out.println("<p><a href=\"form.html\">폼으로 돌아기기</a></P>");
        out.println("</body></html");

    }
    
    private static String escape(String s){
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "%quot;").replace("'", "&#39;");
    }
}

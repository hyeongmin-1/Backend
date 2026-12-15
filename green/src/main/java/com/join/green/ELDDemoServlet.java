package com.join.green;

import java.io.IOException;
import jakarta.servlet.http.HttpServletResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/el")
public class ELDDemoServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
        Map<String, Integer> scores = new LinkedHashMap<>();
        scores.put("kim",90);
        scores.put("lee",75);

        request.setAttribute("post", PostRepository.findById(3));
        request.setAttribute("tags", List.of("EL","JSTL","JSP"));
        request.setAttribute("scores", scores);
        request.getSession().setAttribute("loginName", "김철수");
        getServletContext().setAttribute("siteName", "application의 사이트 이름");

        request.getRequestDispatcher("/WEB-INF/views/el.jsp").forward(request, response);
    }
    
}

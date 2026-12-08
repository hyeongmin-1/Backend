package com.join.join;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/go-redirect")
public class RedirectServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        request.setAttribute("msg", "redirect 전에 넣은 값");
        response.sendRedirect(request.getContextPath() + "/target?from=redirect");
    }    
}

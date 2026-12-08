package com.guri.guri;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/shared")
public class SharedFieldServlet extends HttpServlet{
    private String name;

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        name = request.getParameter("name");
        String local = request.getParameter("name");
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        response.setContentType("text/plain; charset=UTF-8");
        response.getWriter().println("지역 변수 = " + local + ", 필드 = " + name);
    }
}

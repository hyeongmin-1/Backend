package com.join.join;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/echo") 
public class EchoServlet extends HttpServlet{
    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("요청 인코딩 = " + request.getCharacterEncoding());
        out.println("name       = " + request.getParameter("name"));
    }
    
}

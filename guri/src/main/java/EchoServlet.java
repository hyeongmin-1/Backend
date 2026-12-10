package com.guri.guri;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/echo")
public class EchoServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException{
        print(request,response);
    }
    @Override 
    protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException{
        request.setCharacterEncoding("UTF-8");
        print(request,response);
    }
    
    private void print(HttpServletRequest request,HttpServletResponse response) throws IOException{
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("method      = " + request.getMethod());
        out.println("queryString = " + request.getQueryString());
        out.println("contentType = " + request.getContentType());
        out.println("title       = " + request.getParameter("title"));
        out.println("content     = " + request.getParameter("content"));
    }
}

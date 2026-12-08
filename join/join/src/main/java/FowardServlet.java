package com.join.join;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/go-foward")
public class FowardServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException{
        request.setAttribute("msg", "foward 전에 넣은 값");
        request.getRequestDispatcher("/target?from=foward").forward(request, response);
    }
    
}

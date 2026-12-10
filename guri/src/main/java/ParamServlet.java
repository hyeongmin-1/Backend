package com.guri.guri;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Map;

@WebServlet("/param")
public class ParamServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();

        //배열 하나 만들어서 3항 연산자로 밸류값 호출
        out.println("name = " + request.getParameter("name"));
        out.println("age = [" + request.getParameter("age") + "]");
        String [] hobbies = request.getParameterValues("hobby");
        out.println("hobby = " + (hobbies == null ? "null" : String.join(",",hobbies)));

        //for문으로 리스트 만들어서 키,밸류값 호출
        out.println("---getParameterMap---");
        for(Map.Entry<String,String[]> e : request.getParameterMap().entrySet()){
            out.println(e.getKey() + "=" + Arrays.toString(e.getValue())); 
        }
    }
}

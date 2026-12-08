package com.guri.guri;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/enc") 
public class EncodingServlet extends HttpServlet{

    @Override 
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        if("latin1".equals(request.getParameter("mode"))){
            response.setContentType("text/plain; charset=UTF-8");
        }else{
            response.setContentType("text/plain; charset=UTF-8");
        }
        PrintWriter out = response.getWriter();
        out.println("응답 인코딩: " + response.getCharacterEncoding());
        out.println("한글 테스트: 가나다 ABC 123");
    }
    
}

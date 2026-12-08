package com.guri.guri;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = {"/shop/cart","/shop/*","*.do"})
public class MappingServlet extends HttpServlet{

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
    HttpServletMapping m = request.getHttpServletMapping();
    response.setContentType("text/plain; charset = UTF-8");
    PrintWriter out = response.getWriter();
    //경로 확인
    out.println("requestURI  = " + request.getRequestURI());
    //파일 이름
    out.println("contextPath = " + request.getContextPath());
    //서블렛주소
    out.println("servletPath  = " + request.getServletPath());
    //지정된 경로에서 추가된 경로 /shop/* <-에서 *가 pathinfo
    out.println("pathInfo   = " + request.getPathInfo());
    //위 웹 서블렛에서 지정된 일치방식 3가지 중 하나
    out.println("일치방식   = " + m.getMappingMatch() + "(" + m.getPattern() + ")");
    }
}

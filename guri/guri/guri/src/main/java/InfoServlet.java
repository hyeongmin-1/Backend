package com.guri.guri;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PipedWriter;
import java.io.PrintWriter;

//@webservlet이 없다면 web.xml에서 <servlet>태그로 추가가능
//다만 @webservlet이 있으면 web.xml에서 추가하더라도 지정된 값이 있기 때문에 
//404 에러가 나니 프로젝트 할때 @webservlet을 사용할지 <servlet>를 사용할지 주의 요망

public class InfoServlet extends HttpServlet {
    @Override 
    public void init() throws ServletException{
        System.out.println("[info] init()호출 - load-on-startup으로 배포할 때 생성");
    }

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        HttpServletMapping m = request.getHttpServletMapping();
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("서블릿 이름 : " + getServletName());
        out.println("매핑 패턴   : " + m.getPattern());
        out.println("요청 URI    : " + request.getRequestURI());
    }
}
package com.join.join;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/scope")
public class ScopeServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        /*세션은 브라우저마다 저장되는 값이 다르므로 다른 브라우저를 사용하면 세션이 달라짐
        서블렛 컨텍스트로 받는 에플리케이션은 브라우저의 관계 없이 열린 총 count를 횟수를 측정해서
        브라우저에 상관없이 총 횟수를 보여줌*/
        HttpSession session = request.getSession();
        ServletContext application = getServletContext();

        request.setAttribute("count", next((Integer)request.getAttribute("count")));
        session.setAttribute("count", next((Integer)session.getAttribute("count")));
        application.setAttribute("count", next((Integer)application.getAttribute("count")));

        response.setContentType("text/platin; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("request       count = " + request.getAttribute("count"));
        out.println("session       count = " + session.getAttribute("count"));
        out.println("application    count = " + application.getAttribute("count"));
    }

    private Integer next(Integer n){
        return n == null ? 1: n + 1;
    }
    
}

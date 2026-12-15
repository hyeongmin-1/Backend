package com.join.hyeongmin;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/easy-join","/join/form"})
public class EasyJoinServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException,ServletException{
        
        request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
        
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException,ServletException{
        request.setCharacterEncoding("UTF-8");                     

        String q = request.getParameter("userName");        
        String p = request.getParameter("userEmail");
        
        String userName = (q == null) ? "" : q.trim();
        String userEmail = (p == null) ? "" : p.trim();
        
        String errMsg = null;
        
        if(userName.isBlank()){
            errMsg = "이름을 입력하세요.";          
        }else if(userEmail.isBlank() || !userEmail.contains("@")){
            errMsg = "올바른 이메일을 입력하세요";            
        }else            
        
        if(errMsg != null){
            request.setAttribute("errMsg", errMsg);
            request.setAttribute("userName", userName);
            request.setAttribute("userEmail", userEmail);
            request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
            return ;
        }

        request.setAttribute("userName", userName);
        request.setAttribute("userEmail", userEmail);
        request.getRequestDispatcher("/WEB-INF/views/easyJoinResult.jsp").forward(request, response);

        
    }
   


}

package com.join.join;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/order/done")
public class OrderDoneServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException{
        OrderStore store = OrderStore.of(getServletContext());
        Order order = null;
        try{
            order = store.find(Integer.parseInt(request.getParameter("id")));
        }catch(NumberFormatException e){
            order = null;
        }
        if(order == null){
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return ;
        }
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<p>주문완료 #" + order.getId() + " : " + order.getItem() + " X " + order.getQty() + "</p>");
        out.println("<p>전체 주문수: " + store.count() + "</p>");
    } 
    
    
}

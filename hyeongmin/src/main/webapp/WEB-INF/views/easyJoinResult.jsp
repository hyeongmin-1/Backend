<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isElignored="false" %>
<%  
    String userName = (String) request.getAttribute("userName");
    String userEmail = (String) request.getAttribute("userEmail");

%>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title>가입완료</title>
    </head>
    <body>
        <h1>가입이 완료되었습니다.</h1>
        <p><%= userName %></p>
        <p><%= userEmail %></p>
    </body>
</html>
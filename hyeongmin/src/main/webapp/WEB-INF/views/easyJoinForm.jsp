<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% 
    String errMsg = (String) request.getAttribute("errMsg");
    String userName = (String) request.getAttribute("userName");
    String userEmail = (String) request.getAttribute("userEmail");

    if(errMsg == null || errMsg.isBlank()){
        errMsg = "";
    }
    if(userName == null || userName.isBlank()){
        userName = "";
    }
    if(userEmail == null || userEmail.isBlank()){
        userEmail = "";
    }


%>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title>입력폼</title>
    </head>
    <body>
        <h1>입력폼</h1>        
        <% if(!errMsg.isBlank()){ %><p style="color:red;"><%= errMsg %></p><% } %>
        <form action="${pageContext.request.contextPath}/easy-join" method="post">
            <p>userName<input type="text" id="userName" name="userName" value="<%= userName %>"></p>
            <p>userEmail<input type="text" id="userEmail" name="userEmail" value="<%= userEmail %>"></p>
            <button type="submit">가입하기</button>
        </form>
    </body>
</html>
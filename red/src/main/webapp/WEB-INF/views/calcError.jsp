<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<% 
    String error = exception.getClass().getSimpleName();
    if(error.equals(NumberFormatException e)){
        out.println("a와b에는 숫자를 넣어야 합니다")
    }else(error.equals(ArithmeticException e)){
        out.println("b는 0이 아니어야 합니다.")
    }
%>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title>계산 오류</title>
    </head>
    <body>
        <h1>계산 할 수 없습니다</h1>
        <p>오류 종류: <%= exception.getClass().getSimpleName() %></p>
        <p>a와 b에 숫자를 넣고, b는 0이 아니어야 합니다.</p>
    </body>
</html>
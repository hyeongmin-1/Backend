<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title><c:out value="${param.title}"/>도서 관리 시스템</title>
        <style>
            body{
                font-family: "Malgun Gothic",sans-serif; 
                margin:24px;
                
            }
            table{
                width: 100%;
                border-collapse: collapse;
                margin-top:20px;
                
            } 
            th,td{
                border:1px solid #ccd;
                padding: 12px;
                text-align: center;
            }
            .book-form p{
                display: flex;
                align-items: center;                
            }
            .book-form label{
                width: 90px;
            }
        </style>
    </head>
    <body>
    <header><a href="<c:url value='/books/booklist'/>">도서 목록</a></header>
    <hr>

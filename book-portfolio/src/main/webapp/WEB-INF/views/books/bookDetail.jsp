<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="/WEB-INF/views/books/layout/header.jsp">
    <jsp:param name="title" value="도서 상세 정보"/>
</jsp:include>
<h1> 도서 상세 정보</h1>
<c:choose>
    <c:when test="${empty book}">
        <p> 등록된 도서가 없습니다.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>번호</th>                
                <th>제목</th>                
                <th>저자</th>                
                <th>출판사</th>                
                <th>가격</th>                
                <th>책 소개</th>                
                <th>출간일</th>                
            </tr>   
            <tr>
                <td>${book.bookId}</td>
                <td>${book.title}</td>
                <td>${book.author}</td>
                <td>${book.publisher}</td>
                <td><fmt:formatNumber value="${book.price}" pattern="#,##0"/></td>
                <td>${book.description}</td>
                <td><fmt:formatDate value="${book.createdDate}" pattern="yyyy-MM-dd"/></td>
            </tr>          
        </table>
    </c:otherwise>
</c:choose>
<p><a href="<c:url value='/books/booklist'/>"/><button>목록으로 돌아가기</button></p>
<jsp:include page="/WEB-INF/views/books/layout/footer.jsp"/>
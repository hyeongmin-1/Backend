<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<jsp:include page="/WEB-INF/views/books/layout/header.jsp">
    <jsp:param name="title" value="도서 목록" />
</jsp:include>
<h1>도서 관리 시스템</h1>
<form action="<c:url value='/books/booklist'/>" method="get">
    <input name="b" value="${fn:escapeXml(param.b)}"><button>검색</button>   
</form>
<c:if test="${not empty param.b}">
    <p>검색어 '<c:out value="${param.b}" />'의 결과 ${fn:length(booklist)}건</p>
</c:if>
<c:choose>
    <c:when test="${empty booklist}">
        <p>등록된 도서가 없습니다</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>번호</th>
                <th>표지</th>
                <th>제목</th>
                <th>저자</th>
                <th>출판사</th>
                <th>가격</th> 
            </tr>               
                <c:forEach var="b" items="${booklist}" varStatus="s">
                    <tr>
                        <td>${b.bookId}</td>
                        <td>
                            <c:choose>
                                <c:when test="${not empty b.savedFileName}">
                                    <img src="${pageContext.request.contextPath}/books/image?name=${b.savedFileName}" width="70" height="100">
                                </c:when>
                                <c:otherwise>
                                    <img src="${pageContext.request.contextPath}/images/default-cover.png" width="70" height="100">
                                </c:otherwise>
                            </c:choose>
                        </td>                        
                        <td>                            
                            <c:url var="titleUrl" value="/books/detail"><c:param name="id" value="${b.bookId}"/></c:url>
                            <a href="${titleUrl}"><c:out value="${fn:length(b.title) > 20 ? fn:substring(b.title,0,20) += '...' : b.title}"/></a>
                        </td>
                        <td>${b.author}</td>
                        <td>${b.publisher}</td>                        
                        <td><fmt:formatNumber value="${b.price}" pattern="#,##0" /></td>                        
                    </tr>
                </c:forEach>            
        </table>
    </c:otherwise>
</c:choose>
<jsp:include page="/WEB-INF/views/books/layout/footer.jsp"/>

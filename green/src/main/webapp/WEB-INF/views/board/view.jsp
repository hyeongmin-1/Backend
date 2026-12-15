<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="게시글 보기" />
</jsp:include>
<h1><c:out value="${post.title}" /></h1>
<p>작성자 <c:out value="${post.writer}" /> 조회 <fmt:formatNumber value="${post.views}" pattern="#,##0" /> . <fmt:formatDate value="${post.createdDate}" pattern="yyyy-MM-dd HH:mm" /></p>
<div style="white-space: pre-wrap"><c:out value="${post.content}" /></div>
<p><a href="<c:url value='/board/list'/>">목록</a></p>
<jsp:include page="/WEB-INF/views/layout/footer.jsp" />
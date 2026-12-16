<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/books/layout/header.jsp">
    <jsp:param name="title" value="도서 등록"/>
</jsp:include>
<h1> 도서 등록 (썸네일 포함)</h1>
<c:if test="${not empty errorMessage}">
    <p style="color:red;">
        <c:out value="${errorMessage}"/>
    </p>
</c:if>
<form class="book-form" action="<c:url value='/books/new-cover'/>" method="post" enctype="multipart/form-data">
    <p><label>제목</label><input type="text" name="title" value="<c:out value='${title}'/>"></p>
    <p><label>저자</label><input type="text" name="author" value="<c:out value='${author}'/>"></p>
    <p><label>출판사</label><input type="text" name="publisher" value="<c:out value='${publisher}'/>"></p>
    <p><label>가격</label><input type="number" name="price" min="0" value="<c:out value='${price}'/>"></p>
    <p><label>한 줄 소개</label><input type="text" name="description" value="<c:out value='${description}'/>"></p>
    <p><label>썸네일</label><input type="file" name="coverImage" accept="image/*"></p>
    <button type="submit">등록하기</button>    
</form>
<jsp:include page="/WEB-INF/views/books/layout/footer.jsp"/>

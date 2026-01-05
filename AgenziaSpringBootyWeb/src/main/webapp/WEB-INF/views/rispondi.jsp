<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:if test="${operation == 'answer'}">
		<c:out value="Il cliente chiede: ${domanda.domanda}"></c:out>
		<form action="${pageContext.request.contextPath}/ad/doanswer" method="post">
		<input type="hidden" name="id" value="${domanda.id}">
		<textarea name="risposta_string"></textarea>
			<button type="submit">Invia risposta</button>
		</form>
		<form action="${pageContext.request.contextPath}/info/benvenuto">
		    <button type="submit">Annulla</button>
		</form>
	</c:if>
	
	<c:if test="${operation == 'delete'}">
		<c:out value="Sei sicuro di voler eliminare la domanda?"></c:out>
		<form action="${pageContext.request.contextPath}/ad/dodeletequestion" method="post">
			<input type="hidden" name="id" value="${domanda.id}">
			<button type="submit">Sì</button>
		</form>
		<form action="${pageContext.request.contextPath}/info/benvenuto">
		    <button type="submit">Annulla</button>
		</form>
	</c:if>
</body>
</html>
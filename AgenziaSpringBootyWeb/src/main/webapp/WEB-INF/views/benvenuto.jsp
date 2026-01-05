<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Benvenuto</title>
</head>
<body>
	<c:if test="${operation == 'subscribe'}">
	<p style="color:red"> Registrazione effettuata!</p>
	</c:if>
	<c:if test="${operation == 'password'}">
	<p style="color:red"> La tua password è stata cambiata!</p>
	</c:if>
	BENVENUTO, ${username}! <p>
	<c:if test="${user == 'admin'}">
	<form action="${pageContext.request.contextPath}/index/insert">
		<button type="submit">Registra utente</button>
	</form>

	<form action="${pageContext.request.contextPath}/index/table">
		<button type="submit">Mostra utenti</button>
	</form>
	<p>
	
	<form action="${pageContext.request.contextPath}/ad/requestnewadvert">
		<button type="submit">Inserisci un annuncio</button>
	</form>	
	
	<form action="${pageContext.request.contextPath}/ad/viewadverts">
		<button type="submit">Visualizza annunci</button>
	</form>
	<p>
	
	</c:if>
	
	<c:if test="${user != 'admin'}">
		<form action="${pageContext.request.contextPath}/ad/viewadverts">
			<button type="submit">Visualizza annunci</button>
		</form>
		<form action="${pageContext.request.contextPath}/index/requestPswEdit">
			<input type="hidden" name="id" value="${idutente}">
			<button type="submit">Modifica password</button>
		</form>
	</c:if>
	<c:if test="${user != 'guest'}">
		<form action="${pageContext.request.contextPath}/ad/goquestions">
			<button type="submit">Visualizza domande</button>
		</form>	
	</c:if>
	<c:if test="${user == 'guest'}">
		<form action="${pageContext.request.contextPath}/ad/goguestquestions">
			<button type="submit">Visualizza le tue domande</button>
		</form>	
	</c:if>
</body>
</html>
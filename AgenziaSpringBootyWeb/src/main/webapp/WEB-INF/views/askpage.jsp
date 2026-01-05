<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Fai una domanda</title>
</head>
<body> 
	<form action="${pageContext.request.contextPath}/ad/doask" method="post">
		<%@ page import="java.time.LocalDateTime, java.time.format.DateTimeFormatter" %>
		<%
		    LocalDateTime now = LocalDateTime.now();
			String formatOra = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
		%>	
		<input type="hidden" name="data_string" value="<%= formatOra %>">
		<input type="hidden" name="annuncio_id" value="${annuncio_id}">
		<input type="hidden" name="utente_id" value="${utente_id}">
		<input type="hidden" name="richiedente_id" value="${idutente}">
		<label>Cosa vuoi chiedere? </label>
		<br>
		<textarea name="domanda"></textarea>
		<button type="submit">Chiedi</button>
	</form>	
	        
    <form action="${pageContext.request.contextPath}/ad/viewadverts">
        <button type="submit">Indietro</button>
    </form>
    
</body>
</html>
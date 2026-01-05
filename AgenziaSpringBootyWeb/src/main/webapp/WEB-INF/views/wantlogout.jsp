<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="fragments/admin.jsp" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<meta charset="UTF-8">
<title>Esegui logout?</title>
</head>
<body>
	Sei sicuro di voler eseguire il logout? <p>
	<form action="${pageContext.request.contextPath}/info/dologout" method="post">
		<button type="submit">Sì</button>
	</form>		
	
	<form action="${pageContext.request.contextPath}/info/benvenuto" >
		<button type="submit">No</button>
	</form>
</body>
</html>
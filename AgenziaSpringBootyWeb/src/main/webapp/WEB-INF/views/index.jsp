<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>    
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
	<c:if test="${authorized == 'no'}">
	<p style="color:red">
	Devi eseguire il login per visualizzare questa pagina.
	</c:if>
	
	<c:if test="${authorized == 'mistake'}">
	<p style="color:red">
	Credenziali sbagliate
	</c:if>
	
	<form method="post">
		<input type="hidden" name="username" value=" ">
		<label>Email: </label> 
			<input type="text" name="email">
	<p>
		<label>Password: </label>
			<input type="password" name="password">
			<button type="submit">Login</button>
	<P>
	</form>
	
	Non sei registrato? <p>
	<form action="${pageContext.request.contextPath}/index/insert">
	<input type="hidden" name="operation" value="subscribe">
		<button type="submit">Iscriviti!</button>
 	</form>
</body>
</html>
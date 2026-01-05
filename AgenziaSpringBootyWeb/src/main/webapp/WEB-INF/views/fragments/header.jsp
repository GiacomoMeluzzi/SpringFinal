<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>    
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<meta charset="UTF-8">
<title></title>
</head>
<body>
	<form method="get" action="${pageContext.request.contextPath}/info/wantlogout">
	<button type="submit" class="logout-button">Logout</button>
	</form>
</body>
</html>
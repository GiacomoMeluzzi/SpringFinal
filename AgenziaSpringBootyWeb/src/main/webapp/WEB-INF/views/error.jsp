<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>        
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<meta charset="ISO-8859-1">
<title>OPS</title>
</head>
<body>
Qualcosa è andato storto... 
<p>
<c:if test="${errorcode != null}"></c:if>
Se vuoi contattare l'assistenza, il codice errore è ${errorcode} </p>
			</body>
			<form action="${pageContext.request.contextPath}/info/benvenuto">
		        <button type="submit">Indietro</button>
		    </form>
</html>
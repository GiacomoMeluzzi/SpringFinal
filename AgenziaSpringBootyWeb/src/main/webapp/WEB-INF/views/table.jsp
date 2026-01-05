<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Utenti</title>
</head>
<body>
	<c:if test="${goback == null}">
    <h2>Elenco Utenti</h2>
    </c:if>
	<c:if test="${goback == 'adverts'}">
    <h2>Dati utente</h2>
    </c:if>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Nome</th>
                <th>Cognome</th>
                <th>Email</th>
                <th>Telefono</th>
                <th>Ruolo</th>
                <th></th>
                <th></th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="utente" items="${utenti}">
                <tr>
                    <td>${utente.id}</td>
                    <td>${utente.username}</td>
                    <td>${utente.nome}</td>
                    <td>${utente.cognome}</td>
                    <td>${utente.email}</td>
                    <td>${utente.telefono}</td>
                    <td>${utente.ruolo_nome}</td> 
		                <td>
		                	<form action="${pageContext.request.contextPath}/index/editrequest">
		                		<input type="hidden" name="id" value="${utente.id}">
		                		<button>Modifica</button>
		                	</form>
		                </td>
		              	<td>
		                	<form action="${pageContext.request.contextPath}/index/deleterequest">
		                		<input type="hidden" name="id" value="${utente.id}">
		                		<button>Elimina</button>
		                	</form>
		                </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
	<c:if test="${goback == null}">
    <form action="${pageContext.request.contextPath}/info/benvenuto">
        <button type="submit">Indietro</button>
    </form>
    </c:if>
    <c:if test="${goback == 'adverts'}">
    <form action="${pageContext.request.contextPath}/ad/viewadverts">
        <button type="submit">Indietro</button>
    </form>
    </c:if>
</body>
</html>
<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Domande</title>
</head>
<body>
	<c:if test="${deleted == 'yes'}">
		<p style='color:red'> Domanda eliminata!</p>
	</c:if>
	<table border="1">
    <thead>
        <tr>
            <th>Data Domanda</th>
            <th>Domanda</th>
            <th>Risposta</th>
            <th>Annuncio</th>
            <c:if test="${user == 'admin'}">
                <th>Utente ID</th>
            </c:if>
            <th>Elimina domanda</th>
            <c:if test="${user == 'user'}">            
                <th></th>
            </c:if>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="domanda" items="${domande}">
            <tr>
                <td>${domanda.data_domanda}</td>
                <td>${domanda.domanda}</td>
                <td>
                    <c:choose>
                        <c:when test="${domanda.risposta != null}">${domanda.risposta}</c:when>
                        <c:otherwise>Nessuna risposta.</c:otherwise>
                    </c:choose>
                </td>
                <td>${domanda.annuncio.titolo}</td>
                <c:if test="${user == 'admin'}">
                    <td><c:out value="${domanda.utente_id}" /></td>
                </c:if>
                <td>
                    <form action="${pageContext.request.contextPath}/ad/requestanswer">
                        <input type="hidden" name="id" value="${domanda.id}">
                        <input type="hidden" name="operation" value="delete">
                        <button type="submit">Elimina</button>
                    </form>
                </td>
                <c:if test="${user == 'user'}">
                    <td>
                        <form action="${pageContext.request.contextPath}/ad/requestanswer">
                            <input type="hidden" name="id" value="${domanda.id}">
                            <input type="hidden" name="operation" value="answer">
                            <button type="submit">Rispondi</button>
                        </form>
                    </td>
                </c:if>
            </tr>
        </c:forEach>
    </tbody>
</table>
        
    <form action="${pageContext.request.contextPath}/ad/viewadverts">
        <button type="submit">Indietro</button>
    </form>
    
</body>
</html>
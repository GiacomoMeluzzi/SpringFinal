<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nuovo Utente</title>
</head>
<body>
    <h2>Registrazione Utente</h2>
    <form method="post">
        <p>
            <label>Email: </label>
            <input type="email" name="email" required>
        </p>
        <p>
            <label>Username: </label>
            <input type="text" name="username" required>
        </p>
        <p>
            <label>Password: </label>
            <input type="password" name="password" required>
        </p>
        <p>
            <label>Nome: </label>
            <input type="text" name="nome" placeholder="Opzionale">
        </p>
        <p>
            <label>Cognome: </label>
            <input type="text" name="cognome" placeholder="Opzionale">
        </p>
        <p>
            <label>Telefono: </label>
            <input type="text" name="telefono" placeholder="Opzionale">
        </p>
        <c:choose>
        <c:when test="${user == 'admin'}">
        <p>
            <label>Ruolo: </label>
            <select name="ruolo_id" required>
                <option value="">-- Seleziona Ruolo --</option>
                <option value="1">Admin</option>
                <option value="2">Utente</option>
                <option value="3">Guest</option>
            </select>
        </p>
        </c:when>
	        <c:when test="${user != 'admin'}">
	        <input type="hidden" name="ruolo_id" value="3">
	        </c:when>
        </c:choose>
        <p>
            <button type="submit">Registra</button>
        </p>
    </form>

		    <form action="${pageContext.request.contextPath}/info/benvenuto">
		        <button type="submit">Indietro</button>
		    </form>

</body>
</html>
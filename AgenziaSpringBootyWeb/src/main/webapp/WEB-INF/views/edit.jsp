<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifica Utente</title>
</head>
<body>
<c:if test="${operation == 'update'}">
    <h2>Modifica Utente</h2>
    <form method="post" action="${pageContext.request.contextPath}/index/doedit">
    	<input type="hidden" name="id" value="${utente.id}">
        <p>
            <label>Email: </label>
            <input type="email" name="email" required value="${utente.email}">
        </p>
        <p>
            <label>Username: </label>
            <input type="text" name="username" required value="${utente.username}">
        </p>
        <p>
            <label>Password: </label>
            <input type="text" name="password" required value="${utente.password}">
        </p>
        <p>
            <label>Nome: </label>
            <input type="text" name="nome" placeholder="Opzionale" value="${utente.nome}">
        </p>
        <p>
            <label>Cognome: </label>
            <input type="text" name="cognome" placeholder="Opzionale" value="${utente.cognome}">
        </p>
        <p>
            <label>Telefono: </label>
            <input type="text" name="telefono" placeholder="Opzionale" value="${utente.telefono}">
        </p>
        <p>
            <label>Ruolo: </label>
            <select name="ruolo_id" required>
                <option value="">-- Seleziona Ruolo --</option>
                <option value="1" <c:if test="${utente.ruolo_id == 1}">selected</c:if> >Admin</option>
                <option value="2" <c:if test="${utente.ruolo_id == 2}">selected</c:if> >Utente</option>
                <option value="3" <c:if test="${utente.ruolo_id == 1}">selected</c:if> >Guest</option>
            </select>
        </p>
        <p>
            <button type="submit">Modifica</button>
        </p>
    </form>
</c:if>
<c:if test="${operation == 'delete'}">
			<form action="${pageContext.request.contextPath}/index/dodelete" method="post">
				<input type="hidden" name="id" value="${utente.id}">
				Sei sicuro di voler eliminare ${utente.username}? <p>
		        <button type="submit">Sì</button>
		    </form>
				
			<form action="${pageContext.request.contextPath}/info/benvenuto">
		        <button type="submit">No</button>
		    </form>
	<p>
</c:if>
<c:if test="${operation == 'password'}">
	<form action="${pageContext.request.contextPath}/index/doPswEdit" method="post">
		<label>Nuova password: </label>
		<input type="password" name="nuovapassword">
		<button type="submit">Conferma</button>
	</form>
</c:if>
		    <form action="${pageContext.request.contextPath}/info/benvenuto">
		        <button type="submit">Indietro</button>
		    </form>

</body>
</html>
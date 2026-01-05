<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nuovo Annuncio</title>
</head>
<body>
    <h2>Registrazione Annuncio</h2>
    
    <form method="post" action="${pageContext.request.contextPath}/ad/newadvert">
    <%@ page import="java.time.LocalDateTime, java.time.format.DateTimeFormatter" %>
		<%
		    LocalDateTime now = LocalDateTime.now();
			String formatOra = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
		%>	
	<input type="hidden" name="data_string" value="<%= formatOra %>">
	<select name="tipologia_annuncio_id">
		<option value="1">Vendita</option>
		<option value="2">Affitto</option>
	</select>
    <p>
        <label>Città: </label>
        <select name="citta_id">
            <option value="">-- Seleziona Città --</option> 
        <c:forEach items="${citta}" var="citta">
		     <option value="${citta.id}">${citta.nome}</option>
        </c:forEach>
        </select>
    </p>
    <p>
        <label>Utente: </label>
        <select name="utente_id">
            <option value="">-- Seleziona Utente --</option> 
        <c:forEach items="${utenti}" var="utente">
		     <option value="${utente.id}">${utente.username}</option>
        </c:forEach>
        </select>
    </p>
    <p>
        <label>Tipologia Immobile: </label>
        <select name="tipologia_immobile_id">
            <option value="">-- Seleziona Tipologia --</option>
           	<c:forEach items="${immobili}" var="immobile">
		     <option value="${immobile.id}">${immobile.nome}</option>
        </c:forEach>
        </select>
    </p>
    <p>
        <label>Titolo: </label>
        <input type="text" name="titolo" required>
    </p>
    <p>
        <label>Descrizione: </label>
        <textarea name="descrizione"></textarea>
    </p>
    <p>
        <label>Spese Aggiuntive: </label>
        <textarea name="spese_aggiuntive"></textarea>
    </p>
    <p>
        <label>Prezzo: </label>
        <input type="number" name="prezzo" required>
    </p>
    <p>
        <label>Zona: </label>
        <input type="text" name="zona">
    </p>
    <p>
        <label>MQ: </label>
        <input type="number" name="mq">
    </p>
    <p>
        <label>Numero Stanze: </label>
        <input type="number" name="numero_stanze">
    </p>
    <p>
        <label>Piano: </label>
        <input type="number" name="piano">
    </p>
    <p>
        <label>Ascensore: </label>
        <input type="checkbox" name="esiste_ascensore" value="1">
    </p>
    <p>
        <label>Garage: </label>
        <input type="checkbox" name="esiste_garage" value="1">
    </p>
    <p>
        <label>Posto Auto Assegnato: </label>
        <input type="checkbox" name="esiste_posto_auto_assegnato" value="1">
    </p>
    <p>
        <label>Terrazzo: </label>
        <input type="checkbox" name="esiste_terrazzo" value="1">
    </p>
    <p>
        <button type="submit">Salva Annuncio</button>
    </p>
</form>

		    <form action="${pageContext.request.contextPath}/info/benvenuto">
		        <button type="submit">Indietro</button>
		    </form>

</body>
</html>
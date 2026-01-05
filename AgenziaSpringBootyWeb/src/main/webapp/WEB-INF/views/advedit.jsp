<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifica Annuncio</title>
</head>
<body>
    <h2>Modifica Annuncio</h2>
    
    <c:if test="${operation == 'edit'}">
    <form method="post" action="${pageContext.request.contextPath}/ad/doadvedit">
    <input type="hidden" name="id" value="${annuncio.id}">
	<%@ page import="java.text.SimpleDateFormat" %>
	<%
	 	lepackage.model.Annuncio annuncio = (lepackage.model.Annuncio) request.getAttribute("annuncio");
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
	    String formattedOra = sdf.format(annuncio.getData_pubblicazione());
	%>
	<input type="hidden" name="data_string" value="<%= formattedOra %>">
	<label>Tipologia Annuncio</label>
		<select name="tipologia_annuncio_id">
			<option value="1"
			<c:if test="${annuncio.tipologia_annuncio_id == 1}">selected</c:if>
			>Vendita</option>
			<option value="2"
			<c:if test="${annuncio.tipologia_annuncio_id == 2}">selected</c:if>
			>Affitto</option>
		</select>
		<p>
        <label>Città: </label>
        <select name="citta_id">
            <option value="">-- Seleziona Città --</option> 
        <c:forEach items="${citta}" var="citta">
		     <option value="${citta.id}" <c:if test="${annuncio.citta_id == citta.id}">selected</c:if>
		     >${citta.nome}</option>
        </c:forEach>
        </select>
    </p>
    <p>
        <label>Utente: </label>
        <select name="utente_id">
            <option value="">-- Seleziona Utente --</option> 
        <c:forEach items="${utenti}" var="utente">
		     <option value="${utente.id}" <c:if test="${annuncio.utente_id == utente.id}">selected</c:if>
		     >${utente.username}</option>
        </c:forEach>
        </select>
    </p>
    <p>
        <label>Tipologia Immobile: </label>
        <select name="tipologia_immobile_id">
            <option value="">-- Seleziona Tipologia --</option>
           	<c:forEach items="${immobili}" var="immobile">
		     <option value="${immobile.id}"<c:if test="${annuncio.tipologia_immobile_id == immobile.id}">selected</c:if>
		     >
			 ${immobile.nome}</option>
        </c:forEach>
        </select>
    </p>
    <p>
        <label>Titolo: </label>
        <input type="text" name="titolo" value="${annuncio.titolo}" required>
    </p>
    <p>
        <label>Descrizione: </label>
        <textarea name="descrizione">${annuncio.descrizione}</textarea>
    </p>
    <p>
        <label>Spese Aggiuntive: </label>
        <textarea name="spese_aggiuntive">${annuncio.spese_aggiuntive}</textarea>
    </p>
    <p>
        <label>Prezzo: </label>
        <input type="number" name="prezzo" value="${annuncio.prezzo}" required>
    </p>
    <p>
        <label>Zona: </label>
        <input type="text" name="zona" value="${annuncio.zona}">
    </p>
    <p>
        <label>MQ: </label>
        <input type="number" name="mq" value="${annuncio.mq}">
    </p>
    <p>
        <label>Numero Stanze: </label>
        <input type="number" name="numero_stanze" value="${annuncio.numero_stanze}">
    </p>
    <p>
        <label>Piano: </label>
        <input type="number" name="piano" value="${annuncio.piano}">
    </p>
    <p>
        <label>Ascensore: </label>
        <input type="checkbox" name="esiste_ascensore" value="1"
        	<c:if test="${annuncio.esiste_ascensore == 1}">checked</c:if> 
        	>
    </p>
    <p>
        <label>Garage: </label>
        <input type="checkbox" name="esiste_garage" value="1"
        	<c:if test="${annuncio.esiste_garage == 1}">checked</c:if> 
        	>
    </p>
    <p>
        <label>Posto Auto Assegnato: </label>
        <input type="checkbox" name="esiste_posto_auto_assegnato" value="1"
        	<c:if test="${annuncio.esiste_posto_auto_assegnato == 1}">checked</c:if> 
        	>
    </p>
   <p>
    <label>Terrazzo: </label>
    <input type="checkbox" name="esiste_terrazzo" value="1"
        <c:if test="${annuncio.esiste_terrazzo == 1}">checked</c:if> 
        >
	</p>
    <p>
        <button type="submit">Salva Annuncio</button>
    </p>
</form>
		    <form action="${pageContext.request.contextPath}/ad/viewadverts">
		        <button type="submit">Annulla</button>
		    </form>
</c:if>

<c:if test="${operation == 'delete'}">
	Eliminare annuncio ${annuncio.titolo}?
<form action="${pageContext.request.contextPath}/ad/doadvdelete" method="post">
	<input type="hidden" name="id" value="${annuncio.id}">
	<button type="submit">Sì</button>
</form>
		    <form action="${pageContext.request.contextPath}/ad/viewadverts">
		        <button type="submit">No</button>
		    </form>
</c:if>

</body>
</html>
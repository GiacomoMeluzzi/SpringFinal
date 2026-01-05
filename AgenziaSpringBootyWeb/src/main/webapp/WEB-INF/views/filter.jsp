<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Scegli filtro</title>
</head>
<body>
		<form action="${pageContext.request.contextPath}/filtro/dofilter" method="post">

	    <label>
	        Tipologia annuncio
	    </label>
	    <select name="tipologia_annuncio_id">
	   			<option value="">-- Tipologia Annuncio --</option>
	            <option value="1">Vendita</option>
	            <option value="2">Affitto</option>
	    </select>
	
	    <br>
	
	    <label>
	        Tipologia immobile
	    </label>
	        <select name="tipologia_immobile_id">
	            <option value="">--  Tipologia Immobile --</option>
	           	<c:forEach items="${immobili}" var="immobile">
			     <option value="${immobile.id}">${immobile.nome}</option>
	        </c:forEach>
        </select>
	
	    <br>
	
	    <label>
	        Città
	    </label>
	        <select name="citta_id">
	            <option value="">-- Città --</option> 
	        <c:forEach items="${citta}" var="citta">
			     <option value="${citta.id}">${citta.nome}</option>
	        </c:forEach>
	        </select>
	
	    <br>
	
	    <label>
	        Prezzo minimo
	    </label>
	    <input type="number" name="prezzo_min">
	
	    <br>
	
	    <label>
	        Prezzo massimo
	    </label>
	    <input type="number" name="prezzo_max">
	
	    <br>
	
	    <label>
	        Mq minimi
	    </label>
	    <input type="number" name="mq_min">
	
	    <br>
	
	    <label>
	        Stanze minime
	    </label>
	    <input type="number" name="stanze_min">
	
	    <br>
	
	    <label>
	        Zona
	    </label>
	    <textarea name="zona"></textarea>
	
	    <br>
	
	    <label>
	        Titolo
	    </label>
	    <textarea name="titolo"></textarea>
	    
	 	<label>
		    Ascensore
		</label>
		<input type="checkbox" name="ascensore" value="1">
		<br>
		
		<label>
		    Garage
		</label>
		<input type="checkbox" name="garage" value="1">
		<br>
		
		<label>
		    Terrazzo
		</label>
		<input type="checkbox" name="terrazzo" value="1">
		<br>
		
		<label>
		    Posto auto assegnato
		</label>
		<input type="checkbox" name="posto_auto" value="1">
		<br>
		
		<label>
		    Nessuna spesa aggiuntiva
		</label>
		<input type="checkbox" name="no_spese" value="1">
		<br>

	    <button type="submit" name="order" value="asc">Ordine ascendente</button>
	    <button type="submit" name="order" value="desc">Ordine discendente</button>

	</form>
	
	<form action="${pageContext.request.contextPath}/ad/viewadverts">
        <button type="submit">Indietro</button>
    </form>
</body>
</html>
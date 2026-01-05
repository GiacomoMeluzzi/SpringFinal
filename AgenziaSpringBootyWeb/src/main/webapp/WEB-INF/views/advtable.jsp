<%@ include file="fragments/header.jsp" %>
<%@ include file="fragments/admin.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Annunci</title>
</head>
<body>

	<form action="${pageContext.request.contextPath}/filtro/requestfilter">
		<button type="submit">Filtra annunci</button>
	</form>
	
	<h2>Elenco Annunci</h2>
<c:if test="${done == 'yes'}">
<p style="color:red"> Annuncio inserito!
</c:if>
<c:if test="${operation == 'edit'}">
<p style="color:red"> Annuncio modificato!
</c:if>
<c:if test="${operation == 'delete'}">
<p style="color:red"> Annuncio eliminatio!
</c:if>
	<table border="1">
    <thead>
        <tr>
            <c:if test="${user == 'admin'}">
                <th>ID</th>
            </c:if>
            <th>Titolo</th>
            <th>Tipologia Annuncio</th>
            <th>Prezzo</th>
            <th>Città</th>
            <th>Zona</th>
            <th>Tipologia</th>
            <th>Mq</th>
            <th>Stanze</th>
            <th>Piano</th>
            <th>Posto auto</th>
            <th>Garage</th>
            <th>Ascensore</th>
            <th>Terrazzo</th>
            <th>Spese aggiuntive</th>
            <th>Venditore</th>
            <c:if test="${user == 'guest'}">
				   <th></th>
				</c:if>
            <c:if test="${user == 'admin'}">
                <th>Visualizzazioni</th>
            </c:if>
            <th>Descrizione</th>
            <c:if test="${user == 'admin'}">
                <th>Modifica</th>
                <th>Elimina</th>
                <th>Dati cliente</th>
            </c:if>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="annuncio" items="${annunci}">
            <tr>
                <c:if test="${user == 'admin'}">
                    <td>${annuncio.id}</td>
                </c:if>
                <td>${annuncio.titolo}</td>
                <td>${annuncio.tipologia_annuncio.nome}</td>
                <td>${annuncio.prezzo}€</td>
                <td>${annuncio.citta.nome}</td>
                <td>${annuncio.zona}</td>
                <td>${annuncio.tipologia_immobile.nome}</td>
                <td>${annuncio.mq}</td>
                <td>${annuncio.numero_stanze}</td>
                <td>${annuncio.piano}</td>
                <td>
                    <c:choose>
                        <c:when test="${annuncio.esiste_posto_auto_assegnato == 1}">Sì</c:when>
                        <c:otherwise>No</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${annuncio.esiste_garage == 1}">Sì</c:when>
                        <c:otherwise>No</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${annuncio.esiste_ascensore == 1}">Sì</c:when>
                        <c:otherwise>No</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${annuncio.esiste_terrazzo == 1}">Sì</c:when>
                        <c:otherwise>No</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${annuncio.spese_aggiuntive != null}">${annuncio.spese_aggiuntive}</c:when>
                        <c:otherwise>No</c:otherwise>
                    </c:choose>
                </td>
                <td>${annuncio.utente.username}</td>
                <c:if test="${user == 'admin'}">
                    <td>${annuncio.numero_visualizzazioni}</td>
                </c:if>
                <td>${annuncio.descrizione}</td>
				<c:if test="${user == 'guest'}">
				   <td>
                        <form action="${pageContext.request.contextPath}/ad/goask">
                            <input type="hidden" name="annuncio_id" value="${annuncio.id}">
                            <input type="hidden" name="utente_id" value="${annuncio.utente.id}">
                            <button>Fai una domanda</button>
                        </form>
                    </td>
				</c:if>
                <c:if test="${user == 'admin'}">
                    <td>
                        <form action="${pageContext.request.contextPath}/ad/editannunciorequest">
                            <input type="hidden" name="id" value="${annuncio.id}">
                            <button>Modifica</button>
                        </form>
                    </td>
                    <td>
                        <form action="${pageContext.request.contextPath}/ad/deleteannunciorequest">
                            <input type="hidden" name="id" value="${annuncio.id}">
                            <button>Elimina</button>
                        </form>
                    </td>
                    <td>
                        <form action="${pageContext.request.contextPath}/index/showone">
                            <input type="hidden" name="id" value="${annuncio.utente_id}">
                            <button>Dati cliente</button>
                        </form>
                    </td>
                </c:if>
            </tr>
        </c:forEach>
    </tbody>
	</table>	
	<c:choose>
    	<c:when test="${fromfiltro == 'yes'}">
			<form action="${pageContext.request.contextPath}/ad/viewadverts">
		        <button type="submit">Indietro</button>
		    </form>
   		</c:when>
	    <c:otherwise>
			<form action="${pageContext.request.contextPath}/info/benvenuto">
		        <button type="submit">Indietro</button>
		    </form>
	    </c:otherwise>
    </c:choose>
</body>
</html>
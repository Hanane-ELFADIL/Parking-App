<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Sortie véhicule</title></head>
<body>

<h2>Enregistrer une sortie</h2>

<c:if test="${not empty erreur}">
  <p style="color:red">${erreur}</p>
</c:if>
<c:if test="${not empty success}">
  <p style="color:green">${success}</p>
</c:if>

<c:if test="${not empty ticket}">
  <h3>Reçu de sortie</h3>
  <p>Immatriculation : <strong>${ticket.vehicule.immatriculation}</strong></p>
  <p>Place libérée : <strong>${ticket.place.id}</strong></p>
  <p>Durée : <strong>${ticket.dureeHeures} heure(s)</strong></p>
  <p>Montant à payer : <strong>${ticket.montant} MAD</strong></p>
</c:if>

<form action="sortie" method="post">
  <label>Immatriculation :</label>
  <input type="text" name="immatriculation" required />
  <input type="submit" value="Valider la sortie" />
</form>

<h3>Historique des sorties</h3>
<table border="1">
  <tr><th>ID</th><th>Immat.</th><th>Type</th><th>Montant</th></tr>
  <c:forEach var="t" items="${historique}">
    <tr>
      <td>${t.idTicket}</td>
      <td>${t.vehicule.immatriculation}</td>
      <td>${t.vehicule.type}</td>
      <td>${t.montant} MAD</td>
    </tr>
  </c:forEach>
</table>

<br/><a href="dashboard">Retour au dashboard</a>
</body>
</html>
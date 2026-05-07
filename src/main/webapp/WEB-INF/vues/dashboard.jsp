<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Dashboard</title></head>
<body>

<h2>Tableau de bord — ${parking.nom}</h2>
<p>Adresse : ${parking.adresse}</p>
<p><strong>Places disponibles : ${parking.placesDisponibles}</strong></p>

<h3>État des étages</h3>
<table border="1">
  <tr><th>Étage</th><th>Places libres</th></tr>
  <c:forEach var="etage" items="${parking.etages}">
    <tr>
      <td>Étage ${etage.num}</td>
      <td>${etage.placesLibres}</td>
    </tr>
  </c:forEach>
</table>

<h3>Tickets actifs</h3>
<table border="1">
  <tr><th>ID Ticket</th><th>Immatriculation</th><th>Type</th><th>Place</th></tr>
  <c:forEach var="t" items="${ticketsActifs}">
    <tr>
      <td>${t.idTicket}</td>
      <td>${t.vehicule.immatriculation}</td>
      <td>${t.vehicule.type}</td>
      <td>${t.place.id}</td>
    </tr>
  </c:forEach>
</table>

<a href="entree">Nouvelle entrée</a> |
<a href="sortie">Enregistrer sortie</a> |
<a href="abonnement">Abonnements</a> |
<a href="utilisateur">Utilisateurs</a>

</body>
</html>
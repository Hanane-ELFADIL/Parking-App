<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Abonnements</title></head>
<body>

<h2>Gestion des abonnements</h2>

<c:if test="${not empty erreur}">
  <p style="color:red">${erreur}</p>
</c:if>
<c:if test="${not empty success}">
  <p style="color:green">${success}</p>
</c:if>

<form action="abonnement" method="post">

  <label>Utilisateur :</label>
  <select name="userId">
    <c:forEach var="u" items="${utilisateurs}">
      <c:if test="${u.role == 'client'}">
        <option value="${u.idUser}">${u.nomUser}</option>
      </c:if>
    </c:forEach>
  </select><br/><br/>

  <label>Immatriculation :</label>
  <input type="text" name="immatriculation" required /><br/><br/>

  <label>Date début :</label>
  <input type="date" name="dateDebut" required /><br/><br/>

  <label>Date fin :</label>
  <input type="date" name="dateFin" required /><br/><br/>

  <label>Montant (MAD) :</label>
  <input type="number" name="montant" required /><br/><br/>

  <input type="submit" value="Créer l'abonnement" />
</form>

<h3>Liste des abonnements</h3>
<table border="1">
  <tr><th>ID</th><th>Utilisateur</th><th>Immat.</th>
      <th>Début</th><th>Fin</th><th>Montant</th><th>État</th></tr>
  <c:forEach var="ab" items="${abonnements}">
    <tr>
      <td>${ab.idAb}</td>
      <td>${ab.utilisateur.nomUser}</td>
      <td>${ab.immatriculation}</td>
      <td>${ab.dateDebut}</td>
      <td>${ab.dateFin}</td>
      <td>${ab.montant} MAD</td>
      <td>${ab.etat}</td>
    </tr>
  </c:forEach>
</table>

<br/><a href="dashboard">Retour au dashboard</a>
</body>
</html>
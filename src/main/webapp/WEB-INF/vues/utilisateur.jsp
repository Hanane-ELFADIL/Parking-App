<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Utilisateurs</title></head>
<body>

<h2>Gestion des utilisateurs</h2>

<c:if test="${not empty erreur}">
  <p style="color:red">${erreur}</p>
</c:if>
<c:if test="${not empty success}">
  <p style="color:green">${success}</p>
</c:if>

<form action="utilisateur" method="post">

  <label>Nom complet :</label>
  <input type="text" name="nomUser" required /><br/><br/>

  <label>Mot de passe :</label>
  <input type="password" name="motDePasse" required /><br/><br/>

  <label>Rôle :</label>
  <select name="role">
    <option value="client">Client</option>
    <option value="admin">Admin</option>
  </select><br/><br/>

  <input type="submit" value="Ajouter" />
</form>

<h3>Liste des utilisateurs</h3>
<table border="1">
  <tr><th>ID</th><th>Nom</th><th>Rôle</th></tr>
  <c:forEach var="u" items="${utilisateurs}">
    <tr>
      <td>${u.idUser}</td>
      <td>${u.nomUser}</td>
      <td>${u.role}</td>
    </tr>
  </c:forEach>
</table>

<br/><a href="dashboard">Retour au dashboard</a>
</body>
</html>
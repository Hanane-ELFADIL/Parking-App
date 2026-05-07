<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Entrée véhicule</title></head>
<body>

<h2>Enregistrer une entrée</h2>

<c:if test="${not empty erreur}">
  <p style="color:red">${erreur}</p>
</c:if>
<c:if test="${not empty success}">
  <p style="color:green">${success}</p>
</c:if>

<form action="entree" method="post">

  <label>Immatriculation :</label>
  <input type="text" name="immatriculation" required /><br/><br/>

  <label>Marque :</label>
  <input type="text" name="marque" /><br/><br/>

  <label>Type de véhicule :</label>
  <select name="type" onchange="toggleType(this.value)">
    <option value="voiture">Voiture</option>
    <option value="camion">Camion</option>
  </select><br/><br/>

  <div id="voitureDiv">
    <label>Nombre de portes :</label>
    <input type="number" name="nbrPortes" value="4" min="2" max="5" /><br/><br/>
  </div>

  <div id="camionDiv" style="display:none">
    <label>Longueur (m) :</label>
    <input type="number" name="longueur" value="8" min="4" max="18" /><br/><br/>
  </div>

  <input type="submit" value="Enregistrer l'entrée" />
</form>

<br/><a href="dashboard">Retour au dashboard</a>

<script>
function toggleType(val) {
  document.getElementById('voitureDiv').style.display = (val === 'voiture') ? '' : 'none';
  document.getElementById('camionDiv').style.display  = (val === 'camion')  ? '' : 'none';
}
</script>
</body>
</html>
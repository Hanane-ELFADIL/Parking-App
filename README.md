# 🅿️ Parking-App — Gestion de Parking



##  Description

Application web Java de **gestion de parking** permettant de :
- Enregistrer les **entrées/sorties** de véhicules (voitures et camions)
- Gérer les **places disponibles par étage** en temps réel
- **Calculer automatiquement** le montant selon le type de véhicule et la durée
- Gérer les **abonnements** clients
- **Authentifier** les utilisateurs avec gestion des rôles

Architecture **MVC** avec séparation en couches : `Model → DAO → Métier → Controller → Vue`

---

##  Structure du Projet

```
Parking-App/
├── src/
│   └── main/
│       ├── java/
│       │   └── com.parking/
│       │       ├── controller/
│       │       │   ├── AbonnementServlet.java
│       │       │   ├── DashboardServlet.java
│       │       │   ├── EntreeServlet.java
│       │       │   ├── SortieServlet.java
│       │       │   └── UtilisateurServlet.java
│       │       ├── dao/
│       │       │   ├── IParkingDAO.java
│       │       │   └── ParkingDAOImpl.java
│       │       ├── metier/
│       │       │   ├── IParkingMetier.java
│       │       │   └── ParkingMetierImpl.java
│       │       └── model/
│       │           ├── Vehicule.java       ← classe abstraite
│       │           ├── Voiture.java
│       │           ├── Camion.java
│       │           ├── Ticket.java
│       │           ├── Place.java
│       │           ├── Etage.java
│       │           ├── Parking.java
│       │           ├── Abonnement.java
│       │           ├── Utilisateur.java
│       │           └── Tarif.java
│       └── resources/
│           └── webapp/
│               └── vues/
│                   ├── entree.jsp
│                   ├── sortie.jsp
│                   └── dashboard.jsp
└── pom.xml
```

---

##  Architecture

```
[JSP / Vue]  ←→  [Servlet / Controller]  ←→  [Métier]  ←→  [DAO]  ←→  [Données]
  entree.jsp       EntreeServlet             IParkingMetier   IParkingDAO
  sortie.jsp       SortieServlet             ParkingMetierImpl ParkingDAOImpl
  dashboard.jsp    DashboardServlet
```

**Injection de dépendances :**
```java
// Dans chaque Servlet
metier = new ParkingMetierImpl(new ParkingDAOImpl());
```

---

##  Couche Modèle

### Hiérarchie des véhicules

```
Vehicule (abstraite)
├── Voiture  →  getType() = "voiture"  |  attribut : nbrPortes
└── Camion   →  getType() = "camion"   |  attribut : longueur
```

### Entités principales

| Classe | Rôle |
|--------|------|
| `Vehicule` | Classe abstraite — immatriculation, marque, `getType()` |
| `Voiture` | Hérite Vehicule — nombre de portes |
| `Camion` | Hérite Vehicule — longueur |
| `Ticket` | Entrée d'un véhicule — date, place, montant, durée |
| `Place` | Case de parking — type (voiture/camion), disponibilité |
| `Etage` | Groupe de places — numéro, liste de places |
| `Parking` | Entité principale — nom, ville, liste d'étages |
| `Tarif` | Prix/heure et prix/jour par type de véhicule |
| `Abonnement` | Abonnement client — dates, montant |
| `Utilisateur` | Compte utilisateur — authentification, rôle |

### Tarification (définie dans `ParkingDAOImpl`)

| Type | Prix / Heure | Prix / Jour |
|------|-------------|-------------|
| Voiture | 10.0 MAD | 80.0 MAD |
| Camion | 25.0 MAD | 180.0 MAD |

### Parking (4 étages × 20 places)
- Places **multiples de 5** → réservées aux **camions**
- Autres places → réservées aux **voitures**

---

##  Couche DAO — `IParkingDAO`

```java
List<Place> getPlacesDisponibles(String typeVehicule);
void occuperPlace(String idPlace);
void libererPlace(String idPlace);
void enregistrerTicket(Ticket ticket);
Ticket getTicketActifByImmat(String immatriculation);
List<Ticket> getTicketsActifs();
List<Ticket> getHistorique();
void cloturerTicket(Ticket ticket);
void creerAbonnement(Abonnement abonnement);
Utilisateur authentifier(String nomUser, String motDePasse);
Tarif getTarifByType(String typeVehicule);
Parking getParkingPrincipal();
```

---

##  Couche Métier — `IParkingMetier`

```java
Ticket enregistrerEntree(Vehicule vehicule);
double calculerMontant(Ticket ticket);
Ticket enregistrerSortie(String immatriculation);
boolean creerAbonnement(...);
Utilisateur authentifier(String nomUser, String motDePasse);
```

### Logique de calcul du montant

```java
if (heures >= 24) {
    long jours = heures / 24 + 1;
    return jours * tarif.getPrixJour();   // Tarif journalier
}
return heures * tarif.getPrixHeure();     // Tarif horaire
```

---

##  Couche Controller — Servlets

| Servlet | URL | Rôle |
|---------|-----|------|
| `EntreeServlet` | `/entree` | Enregistrer l'entrée d'un véhicule |
| `SortieServlet` | `/sortie` | Enregistrer la sortie + calculer le montant |
| `DashboardServlet` | `/dashboard` | Afficher l'état du parking en temps réel |
| `AbonnementServlet` | `/abonnement` | Gérer les abonnements clients |
| `UtilisateurServlet` | `/utilisateur` | Gestion des comptes utilisateurs |

---

##  Couche Vue — JSP

| Vue | Description |
|-----|-------------|
| `entree.jsp` | Formulaire d'entrée (immatriculation, type, nb portes / longueur) |
| `sortie.jsp` | Formulaire de sortie + affichage du montant à payer |
| `dashboard.jsp` | Tableau de bord — étages, places libres, tickets actifs |

---

##  Lancement

### Prérequis
- Java JDK 11+
- Maven
- Apache Tomcat 9+

### Démarrage

```bash
# Cloner le projet
git clone https://github.com/Hanane-ELFADIL/Parking-App.git
cd Parking-App

# Compiler avec Maven
mvn clean package

# Déployer le .war sur Tomcat
cp target/Parking-App.war $TOMCAT_HOME/webapps/

# Accéder à l'application
http://localhost:8080/Parking-App/dashboard
```

---

##  Technologies Utilisées

| Technologie | Rôle |
|-------------|------|
| Java (JDK 11+) | Langage principal |
| Jakarta Servlets | Couche Controller (MVC) |
| JSP + JSTL | Couche Vue |
| Maven | Gestion des dépendances |
| Apache Tomcat | Serveur d'application |
| Architecture MVC | Patron de conception |
| DAO Pattern | Accès aux données |

---

## 📄 Licence

Projet académique — Faculté des Sciences et Techniques de Marrakech, 2025/2026.
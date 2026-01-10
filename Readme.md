# Partie 1: Configuration Keycloak
## Configuration de Keycloak – Guide pas à pas

Ce README décrit les étapes de configuration de Keycloak telles qu'illustrées dans les captures d'écran fournies.

---

### 1. Gestion des Realms
Création et visualisation des realms existants dans Keycloak.

![Étape 1](images/keycloak/1.PNG)

---

### 2. Liste des Clients
Affichage des clients existants dans le realm sélectionné.

![Étape 2](images/keycloak/2.PNG)

---

### 3. Création d'un Client – Paramètres généraux
Création d'un nouveau client OpenID Connect avec l'identifiant `app-test`.

![Étape 3](images/keycloak/3.PNG)

---

### 4. Configuration des capacités du Client
Activation des flux d'authentification nécessaires :
* Standard Flow
* Direct Access Grants

![Étape 4](images/keycloak/4.PNG)

---

### 5. Paramètres de Login du Client
Configuration des URLs :
* Root URL
* Redirect URIs
* Web Origins

![Étape 5](images/keycloak/5.PNG)

---

### 6. Création des Rôles (USER)
Création du rôle USER au niveau du realm.

![Étape 6](images/keycloak/6.PNG)

---

### 7. Création des Rôles (ADMIN)
Création du rôle ADMIN au niveau du realm.

![Étape 7](images/keycloak/7.PNG)

---

### 8. Création d'un Utilisateur
Création d'un utilisateur avec les informations de base (username, email, nom, prénom).

![Étape 8](images/keycloak/8.PNG)

---

### 9. Définition du mot de passe
Définition du mot de passe de l'utilisateur (non temporaire).

![Étape 9](images/keycloak/9.PNG)

---

### 10. Attribution des rôles à l'utilisateur
Attribution du rôle ADMIN (et/ou USER) à l'utilisateur créé.

![Étape 10](images/keycloak/10.PNG)

---

### 11. Test d'authentification avec Postman – Mot de passe
Configuration de la requête POST pour obtenir un Access Token en utilisant les credentials de l'utilisateur.

![Étape 11](images/keycloak/11.PNG)

---

### 12. Analyse du JWT Access Token
Décodage et analyse du contenu de l'Access Token (claims, rôles, expiration, etc.).

![Étape 12](images/keycloak/12.PNG)

---

### 13. Analyse du JWT Refresh Token
Décodage et analyse du contenu du Refresh Token.

![Étape 13](images/keycloak/13.PNG)

---

### 14. Test d'authentification avec Refresh Token
Utilisation du Refresh Token pour obtenir un nouveau Access Token sans re-saisir les credentials.

![Étape 14](images/keycloak/14.PNG)

---

### 15. Test d'authentification avec Client ID et Client Secret
Configuration et test de l'authentification en utilisant le Client Credentials Grant (Client ID + Client Secret).

![Étape 15](images/keycloak/15.PNG)

---

### ✅ Résultat final

* ✅ Realm configuré
* ✅ Client OIDC créé avec les bons flux activés
* ✅ Rôles USER et ADMIN définis
* ✅ Utilisateur créé et sécurisé par mot de passe
* ✅ Rôles correctement assignés
* ✅ Tests d'authentification Postman réussis :
    - Authentification par mot de passe
    - Analyse des JWT (Access Token & Refresh Token)
    - Authentification par Refresh Token
    - Authentification par Client Credentials

---

## 📋 Configuration des Tokens (Bonus)

Pour modifier la durée de vie des tokens (Access Token et Refresh Token), rendez-vous dans :

**Realm Settings → Tokens → Access Token Lifespan / Refresh Token Lifespan**

---

Ce setup permet une authentification et une gestion des autorisations via Keycloak pour votre application. 🚀

# Partie 1: Sécuriser une architecture  micro-service Spring Angular avec Keycloak 
Cette partie sert principalement à gérer micro-service Spring Angular avec Keycloak 
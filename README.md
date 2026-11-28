# CRM Manara - Gestion d'Activités

> **Note :** Ce projet est actuellement en **phase de développement (V1)**. Certaines fonctionnalités sont en cours de finalisation.

## Présentation du projet
Le **CRM Manara** est une application web conçue pour simplifier la gestion administrative d'un centre communautaire. Elle permet de faire le pont entre l'administration et les parents pour l'inscription aux activités, le suivi des enfants et la communication interne.

### Fonctionnalités actuelles
* **Gestion des Inscriptions :** Système de validation intelligent (doublons, limites d'âge et places disponibles).
* **Tableau de bord Parent :** Visualisation des activités sous forme de timeline (planning) avec badges de statut (Accepté, Attente, Refusé).
* **Système de Messagerie :** Interface moderne de réception de messages avec affichage dynamique ("Lire la suite").
* **Design Adaptatif :** Interface responsive optimisée pour tablette et mobile via *Media Queries*.

## Stack Technique
* **Backend :** Java 17, Spring Boot, Spring Data JPA.
* **Frontend :** Thymeleaf, HTML5, CSS3, JavaScript.
* **Base de données :** MySQL.
* **Gestion de version :** Git (GitLab Rosemont).

## Installation & Configuration (Mode Dev)

1. **Cloner le projet :**
   ```bash
   git clone https://git.dti.crosemont.quebec/bwu/crm-manara-wu-kabir-gil-hajji.git
   ```

2. **Base de données :**
* Créer une base de données MySQL nommée `manara_db`.
* Configurer vos accès (URL, username, password) dans le fichier :
`src/main/resources/application.properties`

3. **Lancer l'application :**
* Ouvrir le projet dans **IntelliJ IDEA.**
* Recharger le projet **Maven** pour télécharger les dépendances.
* Lancer la classe principale `CrmManaraApplication.java`.

## En cours de développement
* Finalisation du système de marquage "Lu/Non-lu" pour les messages.
* Automatisation des notifications par courriel via EmailService.
* Exportation des rapports d'activités en format PDF.

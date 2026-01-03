# Guide IntelliJ IDEA - Projet Bibliothèque

## Configuration du Projet

### Prérequis
- **Java 17** ou supérieur installé
- **IntelliJ IDEA** (Community ou Ultimate Edition)
- **Maven** (intégré dans IntelliJ)

### Ouvrir le Projet dans IntelliJ

1. Ouvrez IntelliJ IDEA
2. Sélectionnez `File` → `Open`
3. Naviguez vers le dossier du projet et sélectionnez le fichier `pom.xml`
4. Cliquez sur `Open as Project`
5. IntelliJ va automatiquement détecter que c'est un projet Maven et charger les dépendances

### Compiler le Projet

Dans IntelliJ, vous avez plusieurs options pour compiler :

#### Option 1 : Maven Toolbar
1. Ouvrez la vue Maven (cliquez sur `Maven` dans la barre latérale droite)
2. Déroulez `bibliotheque` → `Lifecycle`
3. Double-cliquez sur `compile` pour compiler
4. Ou double-cliquez sur `package` pour créer le JAR

#### Option 2 : Terminal Maven
1. Ouvrez le terminal intégré (`View` → `Tool Windows` → `Terminal`)
2. Exécutez : `mvn clean compile`
3. Pour créer le package : `mvn clean package`

#### Option 3 : Build IntelliJ
1. Allez dans `Build` → `Build Project` (Ctrl+F9 / Cmd+F9)

### Exécuter l'Application

Pour lancer l'application JavaFX :

1. Ouvrez la classe `Main.java`
2. Cliquez sur la flèche verte à côté de `public class Main`
3. Sélectionnez `Run 'Main.main()'`

Ou via Maven :
```bash
mvn javafx:run
```

## Travailler avec Git dans IntelliJ

### Voir les Modifications

1. Ouvrez la vue Git : `View` → `Tool Windows` → `Git` (Alt+9)
2. Ou utilisez `VCS` → `Show Changes` (Alt+9)

### Commit vos Changements

1. Allez dans `VCS` → `Commit` (Ctrl+K / Cmd+K)
2. Sélectionnez les fichiers à commiter
3. Écrivez un message de commit descriptif
4. Cliquez sur `Commit` ou `Commit and Push`

### Push vers GitHub

1. Après avoir commité, allez dans `VCS` → `Git` → `Push` (Ctrl+Shift+K / Cmd+Shift+K)
2. Vérifiez les commits à pousser
3. Cliquez sur `Push`

### Pull les Dernières Modifications

1. Allez dans `VCS` → `Git` → `Pull` (Ctrl+T / Cmd+T)
2. Sélectionnez la branche distante
3. Cliquez sur `Pull`

## Structure du Projet

```
src/main/java/ma/bibliotheque/
├── Main.java                    # Point d'entrée de l'application
├── controller/                  # Contrôleurs JavaFX
│   ├── LivreController.java
│   ├── MembreController.java
│   ├── EmpruntController.java
│   └── MainController.java
├── model/                       # Classes modèles
│   ├── Livre.java
│   ├── Membre.java
│   ├── Emprunt.java
│   └── ...
├── service/                     # Logique métier
│   ├── BibliothequeService.java
│   └── EmpruntService.java
├── dao/                         # Accès aux données
│   └── impl/
└── exception/                   # Exceptions personnalisées
```

## Travail en Équipe

Ce projet est divisé en modules pour le travail d'équipe :

- **Module Livres** : Gestion des livres (Étudiant A)
- **Module Membres** : Gestion des membres (Étudiant B)
- **Module Emprunts** : Gestion des emprunts (Étudiant C)

### Conseils pour Éviter les Conflits

1. **Communiquez** avec votre équipe sur qui travaille sur quoi
2. **Faites des Pull** régulièrement pour avoir la dernière version
3. **Committez souvent** avec des messages clairs
4. **Ne modifiez pas** les fichiers des autres modules sans coordination

## Résolution des Problèmes Courants

### Le projet ne compile pas

1. Vérifiez que Java 17 est bien configuré :
   - `File` → `Project Structure` → `Project` → `SDK` : Sélectionnez Java 17
2. Rechargez les dépendances Maven :
   - Clic droit sur `pom.xml` → `Maven` → `Reload Project`

### JavaFX ne fonctionne pas

Assurez-vous que les modules JavaFX sont bien chargés. IntelliJ devrait gérer cela automatiquement via Maven.

### Problèmes de base de données

Le projet est configuré pour MySQL. Assurez-vous que :
- MySQL est installé et lancé
- Une base de données `bibliotheque` existe
- Les identifiants dans `DatabaseConnection.java` sont corrects

## Ressources Utiles

- [Documentation JavaFX](https://openjfx.io/)
- [Guide Maven](https://maven.apache.org/guides/)
- [Git Basics](https://git-scm.com/book/en/v2/Getting-Started-Git-Basics)

## Support

Pour toute question, contactez votre équipe ou votre enseignant.

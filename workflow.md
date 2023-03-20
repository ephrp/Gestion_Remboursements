Documentation du workflow:
Nous avons utilisé une branche distincte pour chaque nouvelle fonctionnalité ou problème sur lequel nous travvaillons (Mise en pratique du FeatureBranches).

Détails des branches de fonctionnalités 


1. Création de la branche "GestionMonnaie" (nouvelle fonctionnalité dans laquelle nous gérons toutes les manipulations monétaires de facon sécuritaire).
Sur la branche GestionMonnaie, nous ajoutons la classe "Monnaie.java".

2. Création de la branche "GestionException" (nouvelle fonctionnalité dans laquelle nous gérons toutes les types d'exceptions rencontrées). Les différentes types 
d'exception sont : 
Ajout de la classe "ExceptionDonnee.java",
Ajout de la classe "ExceptionFichier.java".

3. Création de la branche "ClasseTests" (nouvelle fonctionnalité dans laquelle nous gérons tous les cas de tests).
Sur cette branche , nous faisons les tests unitaires sur toutes les classes présentes dans le projet.
Les différents types de test sont les classes ajoutées sur la branche : 
"ExceptionFichierTest.java",
"LectureFichierJsonTest,
"MonnaieTest.java",
"OutputFormatTest.java",
"ReclamationsTest.java",
"RemboursementsTest.java",
"ValidationDonneeTest.java.

4. Création de la branche "Reclamation" (nouvelle fonctionnalité dans laquelle les réclamations sonnt gérées). Les différents types de classes ajoutés sur la branche sont:
-"CreationObjetReclamation.java",
-"DonneesTabReclamations.java",
-"Reclamations.java".

5. Création de la branche "GestionValidation" (nouvelle fonctionnalité dans laquelle nous gérons la validation des données et du fichier. Les deux classes ajoutées sont :
-"ValidationDonnee.java",
-"ValidationFichierEntree.java.

6. Création de la branche "FichierDonnee" (nouvelle fonctionnalité dans laquelle nous gérons les fichiers: le format et la lecture du fichier. Les classes ajoutées sur la branche sont : 
-"LectureFichierJson.java",
-"OutputFormat.java"
-"RecuperationDonnee.java"

7. Création de la branche "GestionRemboursements" (nouvelle fonctionnalité dans laquelle nous gérons les remboursements). La seule classe ajoutée est : "Remboursements.java".

Nous avons une branche référentielle centrale (Main). De plus les branches de fonctionnalités peuvent et doivent etre poussé sur la branche centrale (Main).

En somme nous mettons en pratique le Feature Branches (Branches de fonctionnalités).



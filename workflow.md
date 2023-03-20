Documentation du workflow:
Nous avons utilisé une branche distincte pour chaque nouvelle fonctionnalité ou problème sur lequel nous travvaillons (Mise en pratique du FeatureBranches).

Détails des branches de fonctionnalités 


1. Création de la branche "GestionMonnaie" (nouvelle fonctionnalité dans laquelle nous gérons toutes les manipulations monétaires de facon sécuritaire).
Sur la branche GestionMonnaie, nous ajoutons la classe "Monnaie.java".

2. Création de la branche "reclamation" (nouvelle fonctionnalité dans laquelle nous traitons toutes les fonctionnalites de notre projet). Les différentes classes sont : 
Ajout de la classe "ExceptionDonnee.java",
Ajout de la classe "ExceptionFichier.java".
-"CreationObjetReclamation.java",
-"DonneesTabReclamations.java",
-"Reclamations.java".
-"ValidationDonnee.java",
-"ValidationFichierEntree.java.
-"LectureFichierJson.java",
-"OutputFormat.java"
-"RecuperationDonnee.java"
"Remboursements.java".

3. Création de la branche "ClasseTests" (nouvelle fonctionnalité dans laquelle nous gérons tous les cas de tests).
Sur cette branche , nous faisons les tests unitaires sur toutes les classes présentes dans le projet.
Les différentes classes ajoutées sur la branche sont : 
"ExceptionFichierTest.java",
"LectureFichierJsonTest,
"MonnaieTest.java",
"OutputFormatTest.java",
"ReclamationsTest.java",
"RemboursementsTest.java",
"ValidationDonneeTest.java.

Nous avons une branche référentielle centrale (Main). De plus les branches de fonctionnalités peuvent et doivent etre poussé sur la branche centrale (Main).

En somme nous mettons en pratique le Feature Branches (Branches de fonctionnalités).



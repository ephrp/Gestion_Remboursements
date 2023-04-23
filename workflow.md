Documentation du workflow:

Nous avons utilisé une branche distincte pour chaque nouvelle fonctionnalité ou problème sur lequel nous travaillons (Mise en pratique du Feature Branching).

Détails des branches de fonctionnalités 


1. Création de la branche "GestionMonnaie" (nouvelle fonctionnalité dans laquelle nous gérons toutes les manipulations monétaires de facon sécuritaire).

Avant de commencer à travailler sur cette nouvelle fonctionnalité, nous avons une branche à partir de la branche de développement principale (Main).

1.1. Travailler sur la fonctionnalité.

Nous effectuons des modifications nécessaires pour implémenter la nouvelle fonctionnalité dans la branche de fonctionnalité créée.

1.2. Effectuons les commits réguliers.

Sur cette branche de fonctionnalité "GestionMonnaie" nous ajoutons la classe "Monnaie.java" avec un message de commit explicatif "Ajout de Monnaie.java".

Fonctionnalité de la classe "Monnaie.java": Comme il est déconseillé  d'utiliser des types de données réels pour manipuler des valeurs monétaires en raison des
erreurs d'arrondi possibles. Une approche courante pour résoudre ce problème est de créer une classe dédiée appelée "Monnaie" qui gère la manipulation des
valeurs monétaires de manière précise et appropriée.

1.3. Fusionner la branche de fonctionnalité.

Une fois que la fonctionnalité est testée et prête à être intégrée dans la branche de développement, effectuer une demande de fusion (pull request) pour que
les autres membres de l'équipe puissent examiner et valider les modifications. Après l'approbation, fusionner la branche de fonctionnalité dans la branche de développement (Main).

2. Création de la branche "GestionException" (nouvelle fonctionnalité dans laquelle nous gérons toutes les types d'exceptions rencontrées).

Avant de commencer à travailler sur cette nouvelle fonctionnalité, nous avaons créer une branche à partir de la branche de développement principale(Main).

2.1. Travailler sur la fonctionnalité.

2.2. Effectuons les commits réguliers.

Sur cette branche de fonctionnalité "GestionException" nous ajoutons la classe "ExceptionDonnee" avec un message de commit explicatif "Ajout de ExceptionDonnee.java".

Fonctionnalité de la classe "ExceptionDonnee.java":Cette classe permet de gérer les exceptions de données dans le fichier.

2.3. Fusionner la branche de fonctionnalité.


3. Création de la branche "Reclamation" (nouvelle fonctionnalité dans laquelle les réclamations sont gérées).

3.1. Travailler sur la fonctionnalité.

3.2. Effectuons des commits réguliers.

Sur cette branche de fonctionnalité "Reclamation" nous ajoutons les classes "CreationObjetReclamations.java", "DonneesTabReclamations.java" et "Reclamations.java"
avec des messages de commit explicatif respectifs "Ajout de CreationObjetReclamations.java" , "Ajout de DonneesTabReclamations.java" , " Ajout de Reclamations.java"

Fonctionnalités des différentes classes: 
-CreationObjetReclamations.java : Cette classe crée l'objet qui contient toutes les réclamations.
-DonneesTabReclamations.java: Cette classe permet de créer l'objet qui va contenir les données du tableau remboursement.
-Reclamations.java : Cette classe permet d'ecrire dans le fichier de sortie les informations liees au remboursement.

3.3. Fusionner la branche de fonctionnalité.


4. Création de la branche "GestionValidation" (nouvelle fonctionnalité dans laquelle nous gérons la validation des données et du fichier). 

4.1. Travailler sur la fonctionnalité.

4.2. Effectuons les commits réguliers.

Sur cette branche de fonctionnalité "GestionValidation" nous ajoutons les classes suivantes avec un message de commit explicatif.

-ValidationDonnee.java,  "Ajout de ValidationDonnee.java": Cette classe permet de valider les donnees.
-ValidationFichierEntree.java , "Ajout de ValidationFichierEntree.java": Cette classe permet de valider le fichier d'entree.

4.3. Fusionner la branche de fonctionnalité.

5. Création de la branche "FichierDonnee" (nouvelle fonctionnalité dans laquelle nous gérons les fichiers: le format et la lecture du fichier). 

5.1. Travailler sur la fonctionnalité.

5.2. Effectuons des commits réguliers.

Sur cette branche de fonctionnalité "FichierDonnee" nous ajoutons les classes suivantes avec un message de commit explicatif.

Fonctionnalité des différentes classes:

-LectureFichierJson.java : Cette classe permet de lire les fichiers de format JSON.
-RecuperationDonnee.java : Cette classe permet de récupérer les données du fichier entrée.

5.3. Fusionner la branche de fonctionnalité.

6. Création de la branche "GestionRemboursements" (nouvelle fonctionnalité dans laquelle nous gérons les remboursements).

6.1. Travailler sur la fonctionnalité.

6.2. Effectuons des commits réguliers.

Sur cette branche de fonctionnalité , nous ajoutons la classe "Remboursements.java" avec un message de commit explicatif "Ajout de Remboursements.java" et

-La classe "OutputFormat.java" : Cette classe permet de maintenir le format souhaité au fichier de sortie.

Fonctionnalité de la classe "Remboursements.java": Cette classe permet de créer un objet réclamation.

6.3 Fusionner la branche de fonctionnalité.

7. Création de la branche "GestionStatistiques"(nouvelle fonctionnalité dans laquelle nous calculons:
.le nombre de réclamations valides traitées;
• le nombre de réclamations rejetées;
• le nombre de soins déclarés pour chaque type de soin (ne concerne que les réclamations valides).

7.1. Travailler sur la fonctionnalité.

7.2 Effectuons des commits réguliers.

Sur cette branche , nous ajoutons la classe "Statistiques.java" avec un message explicatif "Ajout de Statistiques.java".

7.3. Fusionner la branche de fonctionalité.

8. Création de la branche "ClasseTests" (nouvelle fonctionnalité dans laquelle nous gérons tous les cas de tests).

8.1. Travailler sur la fonctionnalité.

8.2. Effectuons des commits réguliers.

Sur cette branche de fonctionnalité "ClasseTests" nous ajoutons les classes suivantes avec un message de commit explicatif "Ajout de nomClasse.java"

-CreationObjetReclamationsTest.java.
-DonneesTabReclamationsTest.java
-ExceptionDonneeTest.java
-LectureFichierJsonTest.java
-MonnaieTest.java
-OutputFormatTest.java
-ReclamationsTest.java
-RecuperationDonneeTest.java
-RemboursementsTest.java
-StatistiquesTest.java
-ValidationDonneeTest.java
-ValidationFichierEntreeTest.java.

Sur cette branche de fonctionnalité "ClasseTests" nous ajoutons les fichiers suivants pour permettre d'effectuer les tests:

-champSuplementaireReclamationTest.json
-classeManquanteTest.json
-donneeCalculTest.json
-entreeTest.json
-fichierIncorrectTest.json
-fichierStatsTest.json
-moisManquantTest.json
-montantManquantTest.json
-reclamationManquanteTest.json
-schemaInvalideTest.json
-schemaTest.json
-soinManquant.json
-sortieTest.json
-statistiquesTest.json
-statsTest.json

Sur cette branche , nous faisons les tests unitaires sur toutes les classes présentes dans le projet.



8.3. Fusionner la branche de fonctionnalité.

Ci dessus sont citées toutes les branches de fonctionnalités et les détails.

Nous sommes en présence des branches de fonctionnalités (Features branching). De plus sur la branche principale (Main) des fichiers nécessaires au développement du 
projet sont ajoutés directement. 
Le workflow de développement avec des branches de fonctionnalités est utilisé pour permettre une gestion efficace des modifications dans le projet et permettre à chaque
membre de travailler sur les fonctionnalités isolées tout en maintenant l'intégrité du code.
En suivant ces étapes nous contribuons à un processus de développement fluide et bien organisé dans notre projet.


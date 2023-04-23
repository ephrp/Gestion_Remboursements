1- Technologies utilisées : 
	-org.json.*
	-org.everit.json.*;
	-java.text.*;
	-com.google.gson.GsonBuilder;
	-jacoco


2- Compilation et exécution du programme :

	Pour compiler le programme, on a besoin que toutes les technologies (libraires)
	énumérées ci haut-soient présentes.
	Pour exécuter le programme, il faut que ces fichiers soient nécessairement présents:

		- fichier d'entrée : c'est le fichier à traiter

		- fichier de comparaison schema.json: c'est le type fichier json qu'on souhaite traiter.

		- un troisième argument: le json schema qui est requis pour exécuter le projet
		Il va servir à valider le fichier d'entrée (le nombre de champ, le type des
		champs,...)
		Ce JSON schema est conçu pour valider des données JSON pour un cas d'utilisation spécifique.
		Il fournit un ensemble de règles et de contraintes que les données JSON doivent respecter pour être 		
		considérées comme valides selon ce schéma.
		Plus d'informations sur le JSON schema peuvent être trouvées ici: https://json-schema.org/blog/posts/json-schema-in-5-minutes

		- fichier DonneeCalcul.json : c'est le fichier qui contient le taux et le montant 
		maximal de remboursement de tous les contrat. Il est utilisé pour effectuer les calculs.
	
	- S'il manque un des ces fichiers, un message d'erreur correspondant au fichier manquant est
		affiché à la console.
	- Si une donnée est invalide dans le fichier d'entrée, alors un message d'erreur est écrit
		dans le fichier de sortie.
	- Si toutes les données dans le fichier d'entrée sont correctes selon l'énoncé du TP, alors
		un remboursement est émis et écris dans le fichier de sortie.
	
	- Lors de l'exécution du programme compilé, un fichier de statistiques nommé stats.json est crée (s'il n'existe pas déjà) 
	et accumule les statistiques lors de chaque exécution, comme spécifié dans le TP.
	En passant en paramètre (option) les arguments -S et -SR, respectivement, on affiche et réinitialise les statistiques.

	- Pour obtenir le fichier Jar, on peut saisir dans le terminal la commande: 'mvn clean package' et un jar sera généré
	dans le dossier target avec le nom "Remboursement-1.0-SNAPSHOT.jar".
	Pour exécuter le jar, il suffit de se rendre dans le dossier target et entrée en ligne de commande la commande:
	"java -jar Remboursement-1.0-SNAPSHOT.jar fichierEntree.json fichierSortie.json schema.json".
	A cela on pourrait ajouter à la fin soit le paramètre -S ou -SR pour respectivement afficher ou réinitialiser les statistiques.

	- Pour la couverture de tests unitaires, nous avons utilisé Jacoco qui est un outil de couverture de code Java qui permet de mesurer 
	la couverture de code lors de l'exécution des tests. Sa configuration est ajouté dans le POM.
	Pour executer la couverture de tests unitaires, il suffit de taper dans le terminal la commande : "mvn test jacoco:report".
	Cette commande exécutera les tests unitaires et générera un rapport de couverture de code dans le dossier "target/site/jacoco/index.html"
	On peut faire un clic droit sur le fichier index.html à partir d'IntelliJ et l'ouvrir avec un navigateur pour accéder à la couverture.

	- Enfin, une intégration continue (GitLab-CI) est présente sur ce projet et permet d'intégrer et de  tester le code source du
	projet de manière continue et automatique, afin de détecter rapidement les erreurs et les conflits et de faciliter le déploiement de l'application.
	

1- Technologies utilisées: 
	-org.json.*
	-org.everit.json.*;
	-java.text.*;
	-com.google.gson.GsonBuilder;

2- Compilation et execution du programme
	Pour compiler le programme, on a besoin que toutes les technologies (libraires)
	énumérées ci haut-soient présentes.
	Pour executer le programme, il faut que ces fichiers soient nécessairement presents:
		- fichier d'entrée : c'est le fichier à traiter
		- fichier de comparaison schema.json: c'est le fichier json type qu'on souhaite traiter.
		-un troisieme argument: le json schema qui est requis pour executer le projet
		Il va servir à valider le fichier d'entrée (le nombre de champ, le type des
		champs,...)
		- fichier donneeCalcul.json : c'est le fichier qui contient le taux et le montant 
		maximal de remboursement de tous les contrat. Il est utilisé pour effectuer les calculs.
	
	-S'il manque un des ces fichiers, un message d'erreur correspondant au fichier manquant est
		affiché à la console.
	-Si une donnée est invalide dans le fichier d'entrée, alors un message d'erreur est écrit
		dans le fichier de sortie.
	-Si toutes les données dans le fichier d'entrée sont correctes selon l'énoncé du TP, alors
		un remboursement est émis et écris dans le fichier de sortie.
	

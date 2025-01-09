# JAVA5-EXAMEN-ZEROBARTLOMIEJ
examen java5 09/01/2025

le projet est fait selon les consignes, cependant certaines choses manquent.
Tout d'abord, il n'y a pas de couche DAO, toutes autres couches sont présentes.

Deuxièmement, pas de test unitaires.

pour la verifications du CRUD: 
-tout les get fonctionnent
-je ne pouvais pas fair de post delete ni put car postman etait bloqué.
-le projet tourne correctement, pas d'erreur
-port 8080

-pour la creation des tables voici le code: 
spring.jpa.hibernate.ddl-auto=update

definition des end points: 
-url adéquate à la consigne 

pour le livre:
-getAllLivres() 
-deleteLivre(Long id)
-updateLivre(Long id, LivreDTO livreDTO)
-createLivre(LivreDTO livreDTO)
-getLivreById(Long id)

les livreDTO provienne du controller, lors de l'appelle de methode je les faits passer en parametres afin de recuperer les données introduite par l'utilisateur
(@RequestBody)

pour les auteurs: 
-createAuteur(AuteurDTO auteurDTO)
-getAllAuteurs()
-getAuteurById(Long id)

le auteurDTO provient du controller, lors de l'appelle de methode je les faits passer en parametres afin de recuperer les données introduite par l'utilisateur
(@RequestBody)


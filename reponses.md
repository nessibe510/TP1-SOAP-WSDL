# TP1 — SOAP et WSDL

## Partie A — Approche Code-first

### 1. Qu'est-ce que l'approche Code-first ?

L'approche Code-first consiste à commencer par écrire le code Java du service Web. Ensuite, le framework génère automatiquement le contrat WSDL à partir du code.

### 2. Qu'est-ce que le WSDL ?

WSDL signifie Web Services Description Language. C'est un document XML qui décrit un service Web, ses opérations, ses paramètres et les types de données utilisés.

### 3. Qu'est-ce que SOAP ?

SOAP est un protocole de communication qui permet à des applications d'échanger des messages XML.

### 4. Différence entre SOAP 1.1 et SOAP 1.2

SOAP 1.1 utilise généralement le type de contenu `text/xml`, tandis que SOAP 1.2 utilise `application/soap+xml`. Les deux versions ont aussi des différences dans leur format et leur traitement des erreurs.

### 5. Qu'est-ce qu'une SOAP Fault ?

Une SOAP Fault est un message XML qui indique qu'une erreur s'est produite pendant le traitement d'une requête SOAP.

### 6. Tests réalisés

- Test d'emprunt d'un livre avec un ISBN valide.
- Test de retour d'un livre.
- Test avec un ISBN mal formé.
- Test avec un livre indisponible.
- Test de l'attribut `mustUnderstand`.
- Test avec un numéro d'emprunt inconnu.
- Création manuelle d'une SOAP Fault SOAP 1.2.

## Partie B — Questions sur le WSDL et la validation

### 1. Le WSDL publié est-il celui que vous avez fourni ? Contient-il le motif de l'ISBN et le type xs:date ?

Oui. Lorsque `wsdlLocation` est renseigné, le service utilise le WSDL fourni dans le projet. Celui-ci contient le motif de validation de l'ISBN (`IsbnType`) et le type `xs:date` pour `dateRetour`.

### 2. Avez-vous dû modifier 01-emprunter.xml pour qu'il fonctionne ici ? Pourquoi ?

Oui. Nous avons corrigé la déclaration de l'espace de noms XML : `xmlns: bib` a été remplacé par `xmlns:bib`. L'espace après les deux-points rendait la déclaration incorrecte. Le message doit également respecter les espaces de noms définis dans le WSDL.

### 3. Sans @SchemaValidation, l'ISBN 978-2-10 est-il refusé ? Et avec ? Quelle Fault obtenez-vous ?

Sans `@SchemaValidation`, le message n'est pas automatiquement rejeté par le schéma XSD : la validation du motif de l'ISBN n'est pas appliquée.

Avec `@SchemaValidation`, l'ISBN `978-2-10` est refusé, car il ne respecte pas le motif défini dans le WSDL. Nous obtenons une SOAP Fault indiquant une erreur de validation XML (`cvc-pattern-valid`).

### 4. Retirez wsdlLocation de l'annotation et redémarrez : qu'est-ce qui change dans le WSDL publié ?

Sans `wsdlLocation`, le service génère son WSDL à partir des annotations Java et des classes utilisées. Le WSDL publié n'est donc plus nécessairement identique au fichier fourni initialement. Les opérations principales restent présentes, mais certains détails du contrat peuvent changer.

## Conclusion — Choisir et rendre

### 1. Citez deux différences que vous avez observées entre le WSDL de la partie A et celui de la partie B.

- Partie A (Code-first) : le WSDL est généré automatiquement à partir du code Java.
- Partie B (Contract-first) : le WSDL est créé avant le code Java et sert à générer les classes Java.

Une autre différence est que le WSDL de la partie B définit explicitement les types XML, notamment le motif de l'ISBN et le type `xs:date`.

### 2. Si on renomme le champ dateRetour dans le code, quel projet voit son contrat changer ? Quel risque pour les clients ?

C'est le projet Code-first (partie A) qui voit son contrat WSDL changer automatiquement lorsque le champ Java est renommé.

Le risque est de modifier le contrat utilisé par les clients. Ceux-ci peuvent ne plus reconnaître le champ et leurs applications peuvent ne plus fonctionner correctement.

Dans le projet Contract-first (partie B), le contrat reste défini par le WSDL fourni.

### 3. Quelle approche choisiriez-vous pour le service Paiement, appelé par Scolarité (.NET), Bibliothèque (PHP) et le portail (Node.js) ? Et pour un prototype interne de deux jours ?

Pour le service Paiement, je choisirais l'approche Contract-first, car plusieurs applications développées avec des langages différents doivent partager le même contrat WSDL.

Pour un prototype interne de deux jours, je choisirais Code-first, car cette approche permet de commencer rapidement avec le code Java et de générer automatiquement le WSDL.

## Conclusion générale

Dans ce TP, nous avons étudié deux approches de création d'un service Web SOAP : Code-first et Contract-first. Nous avons créé et testé des requêtes SOAP, étudié les WSDL, testé les erreurs SOAP Fault et vérifié la validation XML avec le schéma XSD.
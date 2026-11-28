# Projet Personnel - Application en JavaFX : AdventCalendar (nom provisoire)

## Un calendrier de l'avant digital !

Projet personnel de Noël visant à développer un calendrier de l'Avent en Java avec OpenJFX.

Pour ce projet, j'ai relié l'application à une base de données SQLite, structurée selon le modèle suivant :
![MCD de la base de donnée](MCD.png)

L'application compte deux pages pour le moment :
- La page d'accueil : affiche le calendrier et ses cases.
- La page d'une case : s'adapte dynamiquement au jour sélectionné. Passer le « Jour » en paramètre à la création de la vue « Case » m'a permis d'éviter de créer 24 pages distinctes.

J'envisage d'ajouter une troisième page (une page d'erreur) afin de gérer les problèmes liés à l'année en cours. Pour le moment, la base de données ne contient que les année de 2026 à 2030, qui servent de référence pour charger le thème — ici Moi quand je me réincarne en Slime.
J'ai choisis cette algorithme pour l'automatisation de l'affichage du thème à partie de la base de donnée directement.

Note : Toutes les images ont été générées par IA (via Gemini) hors les images "Cadeau".

## Q&A

### **Pourquoi avoir choisis de faire une base de donnée pour ce projet ?**
Je trouve pertinent qu'une case cochée conserve son état, même après le redémarrage de l'application.

### **Pourquoi avoir généré les images par IA ?**
Je ne sais pas dessiner et je n'ai pas le budget, étant étudiant, pour sous-traiter un graphiste à cette tâche.

<br>
Merci de votre intérêt pour ce projet.

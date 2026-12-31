# Consignes pour le TP noté de semaine 10 du groupe 5 (mercredi)

## Contexte

On vous donne un programme concurrent simulant une course d'athlétisme, où chaque coureur est simulé par un Thread. Les inscriptions sont libres et arrivent un peu au hasard (à chaque fois que l'utilisateur appuie sur Entrée). Le programme est censé assurer le comportement suivant :

* le départ est donné dès qu’il y a un coureur par couloir, mais pas avant
* s’il y a d’autres inscriptions alors qu’il y a un concurrent par piste, les nouveaux coureurs sont refusés
* quand le dernier coureur en lice a fini de courir, la piste est de nouveau libérée et les inscriptions pour la course suivante peuvent commencer à nouveau.

Le programme donné semble fonctionner au premier abord, mais si vous l'ouvrez, vous vous rendrez compte qu'il n'y a aucune synchronisation. Il va falloir y remédier !

## À faire

1. déterminez les possibles accès en compétition : indiquez la variable concernée (fichier et numéro de ligne de sa déclaration), ainsi que les deux lignes contenant les fameux accès en compétition (fichier et numéro de ligne), puis décrivez un scénario (une exécution) qui déclenche cet accès en compétition.
2. déterminez les opérations non atomiques qui pourraient poser problème, le cas échéant, décrivez une exécution problématique possible
3. réparez le programme pour supprimer les accès en compétition et rendre atomiques les séquences d'instructions qui doivent l'être. Pensez aux déclarations des attributs (peuvent-ils être `final` ? faut-il mettre `volatile` ? est-ce que ça suffit ? pensez à `synchronized`)
4. remplacez les boucles d'attente active (`onSpinWait`) par le mécanisme (plus économique en consommation de CPU) `wait`/`notify`/`notifyAll`. Vous pouvez ajouter des `throws InterruptedException` ou bien enrober les appels dans des `try`/`catch`, selon ce qui vous semble le plus raisonnable (ça dépend beaucoup de ce que vous comptez faire dans le `catch`!)

Rendez vos réponses aux questions 1 et 2 dans un fichier `réponses.md` et ainsi que le code (fichiers `.java`) de votre programme corrigé.
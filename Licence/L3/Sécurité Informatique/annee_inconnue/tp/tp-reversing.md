L'abominable Dr Evil a déposé des « bombes binaires » sur les machines de
l'UFR. Chacun(e) d'entre vous doit désamorcer l'une d'entre elles en entrant
correctement 6 mots de passe.

Le TP doit être entièrement effectué sur une machine de l'UFR : vous devez
travailler soit une des machines de la salle, soit à distance sur `lulu`.

Pour télécharger votre bombe, lancez la commande :
`curl --remote-name --remote-header-name --location "lulu:15213/?username=${USER}&usermail=${USER}@lulu&"`
(inutile de vous rappeler qu'il ne faut jamais lancer une commande écrite par
quelqu'un d'autre sans comprendre exactement ce qu'elle fait).

Vous obtiendrez une archive contenant :

  * Un fichier texte `README` qui rappelle à quel nom d'utilisateur est associée
    la bombe ;
      
  * Un exécutable ELF `bomb` qui attend 6 mots de passe ;
  
  * Un fichier `bomb.c` qui contient une partie du code de la bombe (mais pas la
    partie qui teste les mots de passe, bien entendu).
    
Chaque fois que vous lancez le programme `bomb`, celui-ci vous invite à rentrer
les 6 mots de passe dans l'ordre. Pour éviter d'avoir à taper à chaque fois les
mots de passe des phases précédentes, vous pouvez mettre ceux que vous avez déjà
trouvés dans un fichier texte (un mot de passe par ligne, dans l'ordre), et
passer ce fichier texte comme argument à l'exécutable `bomb`.

Un tableau des scores est disponible à l'adresse
`http://si6.informatique.u-paris.fr/dr-evil`. Chaque fois que vous trouvez l'un
des 6 mots de passe pour la première fois, vous gagnez des points. Chaque fois
que vous entrez un mot de passe incorrect, la bombe « explose » et vous perdez
des points. Bien entendu, il est tout à fait possible de modifier l'exécutable
pour l'empêcher complètement d'exploser...

Le TP comporte 6 phases. Toutes les rumeurs sur l'existence d'une soi-disant
7ème phase secrète sont le fruit des délires paranoïaques des quelques
illuminés.


Quelques conseils
=================

Pour trouver les 6 mots de passe, vous aurez besoin de désassembler votre bombe
avec `objdump` et/ou de la débugguer avec `gdb`. Pour chaque phase, plusieurs
méthodes sont possibles ; la seule chose que nous vous demandons est de ne pas
utiliser la force brute (qui consiste à tester des combinaisons au hasard), sauf
si vous avez au préalable modifié l'exécutable pour l'empêcher complètement de
contacter le serveur. Dans le cas contraire, vous risqueriez de surcharger le
réseau.

Voici quelques outils qui pourront vous servir, en plus de `gdb` :

### objdump

La commande shell `objdump -t` affiche la table des symboles d'un fichier
ELF. Celle-ci contient le nom de toutes les fonctions et de toutes les variables
globales du programme, ainsi que leurs adresses. Ces noms peuvent vous fournir
des informations intéressantes.

La commande shell `objdump -d` permet de désassembler un fichier ELF.

### strings

La commande `strings` tente d'afficher toutes les chaînes de caractères
vaguement lisibles contenues dans un fichier

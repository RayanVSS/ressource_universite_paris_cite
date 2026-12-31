*** Tower Defense ***
--Pour lancer le jeu :
Tout d'abord, il faut se mettre dans la repertoire towerdefense. 
Puis il faut produire une repertoire out pour les fichiers de compliation.
On peut le faire en utilisant le command:

$ mkdir -p out


Maintenant on peut compiler les fichiers java du jeu. Pour compiler tous les fichiers .java:

$ find src/ -name "*.java" -print | xargs javac -d out


Enfin notre jeu est prêt a lancer. Une fois la compilation fait, on peut lancer le jeu comme on veut plusieurs fois. Le jeu est lancé avec la commande:

$ java -cp out main.Game

-- Presentation :
Le principe du Tower Defense est de défendre une base de l'attaque des monstres a l'aide de tour
jusqu'a la fin d'une certaine vague ou bien survivre le plus longtemps possible.

Il y a 3 points essentiels a comprendre pour pouvoir jouer au tower defense :
1- La gestion de l'argent (gold), en recuperant les ressources sur la carte ou en tuant les monstres
2- Les tours, vous pouvez poser des tours et les ameliorer par la suite pour faire plus de degat a l'aide l'argent recolte
3- Les Waves/Vagues d'ennemie, chaque vague constitue un nombre fixe de monstre qui augmente au fur et a mesure que vous finissez les waves

Le Tower Defense qui vous est présenté ici se rapproche du jeu BloonsTD; Celui ci codé en Java 11.


-- Mode de jeu :
Il y a 2 modes pour ce TowerDefense :
1- Le mode Normal; constitué de 3 difficultés ou le but est de finir le nombre de vague prédéfini, facile sur 10 vagues, moyen sur 20 vagues et difficile sur 30 vagues.
De plus chaque difficultés a sa propre carte.

    2- Le mode Marathon; Il consiste a faire le plus de vague possible, elle est joué sur la carte difficile du mode Normal pour avoir plus de challenge.


-- Les tours :
Comme dans un mmorpg, nous avons des objets; Chaque tour est representé un a equimenet, au total il y en a 3, ils sont posable sur le jeu a l'aide touche spécifique du clavier :

    1- Epee; Touche A, elle coute 2 de gold et fait 2 point de dégat, c'est votre plus loyal arme ! En début de partie c'est elle qui vous permettra de vous débarasser des premieres vagues grace a son cout pas tres élevé.
    2- Arc; Touche Z, elle coute 5 de gold et fait 5 point de dégat, tenez les ennemis a distance ! C'est la tour qui vous permet d'attaquer de tres loin les ennemis, sentez vous a l'abris grace a elle.
    3- Bombe; Touche E, elle coute 10 de gold et fait 10 point de dégat, BOUM ! La tour qui fait la plus mal aux monstres, tres connues pour les ravages qu'elle fait, a couvert !

-- Les Monstres :
Bien connue de partout, ces monstres sont les terreurs de ce monde, constitués de 3 types de monstres tous reconnaissable avec leurs caracteristque distinct :

    1- Slime, il fait 5 points de degat avec une vitesse normale et vous donne 2 gold a sa mort. Sa caractéristique est qu'il est monstrueusement mignon ! On a tous envie de lui faire un calin... ou pas.
    2- Cyclop, il fait 10 points de degat avec vitesse normale et vous donne 5 gold a sa mort. Qu'est ce qu'il est robuste celui ci ! Il ne faut surtout pas le laisser rentrer dans la maison !
    3- Marabou, il fait 3 points de degat avec une vitesse tres rapide et vous donne 2 gold a sa mort. Il est fou lui, pourquoi il court ? En plus quelle pince... seulement 2 gold, un vrai fou ce type.

    A chaque wave, il y a toujours un monstre de plus qui se rajoute a la bataille, surmenet un cousin, ou un ami, ou un ami d'un ami, d'un ami, d'un ami... bref, fichez nous la paix !
    Je me demande bien a quoi ca leurs sert ce gold et d'ou il provient ? Tant de questions sans réponse !



-- La Maison :
La casa ! Notre base ! Notre bien aimé ! Il y a tellement de facon de décrire ce lieu, la maison est represente sous forme de porte sur les cartes, il peut en avoir une ou plusieurs a la fois.
Chaque porte relie au meme endroit ! Faites attention aux entrés et protégez vous bien des monstres vous n'avez que 100 points de vie !


Le sort de ma maison est entre vos mains !

*** D'ailleurs je parle a qui depuis tout ce temps ? ***
# Ceci est une très brève introduction à l'utilisation de PULP
# qui est une bibliothèque compatible avec Python qui permet
# de formuler et résoudre des problèmes d'optimisation linéaire
# (entière).

# On suppose l'installation de  python3, du module
# PULP et une connaissance basique de Python.
# La page https://coin-or.github.io/pulp/main/index.html
# contient les informations nécessaires et de nombreux exemples.

# On illustre notre propos en écrivant un programme python qui 
# va modéliser et resoudre un simple problème de flot maximum.

# IMPORTER LES FONCTIONS PULP
# Pour commencer on va importer les fonctions du module PULP

from pulp import *

# DEFINIR LES PARAMETRES CONSTANTS
# Ensuite on va définir 
# les paramètres constants du problème qui
# nous intéresse. Ici il s'agit d'un graphe avec 4 noeuds,
# 0 noeud source, 3 noeud destination et fonction capacité
# décrite par la matrice cap.

n=4                            #nombre noeuds
cap=[n*[0] for i in range(n)]  #capacité
cap[0][1]=10
cap[0][2]=10
cap[1][2]=1
cap[1][3]=10
cap[2][3]=10

# CREER LE PROBLEME
# On crée un problème en utilisant un constructeur d'objets PULP
# qui s'appelle LpProblem et qui prend en paramètre le nom du
# problème (ici "maxflow") et le type (ici LpMaximize, alternativement
# LpMinimize si on veut minimiser)                                     

problem=LpProblem("maxflow",LpMaximize)

# CREER LES VARIABLES
# On passe maintenant à la création de variables. Pour ce faire
# on utilise un constructeur d'objets PULP qui s'appelle LpVariable
# et qui prend comme paramètres une syntaxe concrète pour visualiser
# la variable (ici le résultat de la fonction var(i,j) qui est de la forme
#  x_i,j), une borne inférieure (ici 0.0), une borne supérieure
# (ici cap[i][j]) et le type de variable (ici LpContinuous,
# alternativement LpInteger).
# Si on n'a pas de borne inférieure ou supérieure on met
# une valeur par défaut None.

x=[n*[None] for i in range(n)]

def var(i,j):
    return "x_"+str(i)+","+str(j)  #ex x_3,4

for i in range(n):
    for j in range(i+1,n):
        x[i][j]=LpVariable( var(i,j) , 0.0, cap[i][j], LpContinuous)


#DECLARER LA FONCTION OBJECTIF
# Avant de déclarer les contraintes du problème, on déclare la fonction objectif
# en utilisant la notation +=. En général on peut construire d'abord un tableau
# qui contient les termes de la somme et ensuite utiliser la fonction 
# lpSum pour les additionner.

T=[1*x[0][1],1*x[0][2]]   #1 * x_0,1 + 1 * x_0,2
problem += lpSum(T)   #problem =problem + fonction objectif...


#DECLARER LES CONTRAINTES
# Ensuite on peut ajouter autant de contraintes que l'on souhaite au
# problème toujours en utilisant la notation +=. Dans notre exemple on 
# a juste à ajouter les conditions de conservation du flot pour les noeuds
# 1 et 2. Comme pour la création de variables on peut très bien combiner
# la création de contraintes avec des boucles, par exemple.

problem += x[0][1] == x[1][2] + x[1][3]  #<= , >=
problem += x[0][2] + x[1][2] == x[2][3]

# VERIFICATION MODELE, CALCUL SOLUTION ET VISUALISATION
# Avec la méthode writeLP on peut écrire dans un fichier (ici
# maxflowpulp.lp) ce que le système a retenu de nos déclarations. Il faut
# lire le fichier pour vérifier qu'il contient bien les données attendues.
# Ensuite on lance la solution du problème avec la méthode solve,
# et on imprime sur la sortie standard le statut de la solution, 
# la valeur des variables et  la valeur de la fonction objectif.

problem.writeLP("maxflowpulp.lp")
problem.solve()
print("Status:", LpStatus[problem.status])
for v in problem.variables():
    print(v.name, "=", v.varValue)
print("Total value of flow = ", value(problem.objective))







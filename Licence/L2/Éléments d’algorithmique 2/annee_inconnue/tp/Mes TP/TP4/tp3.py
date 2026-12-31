#!/usr/bin/env python3

import sys
import random
from time import perf_counter_ns as clock

try:
    import matplotlib.pyplot as plt
except ModuleNotFoundError:
    sys.exit("Le module matplolib est nécessaire pour ce TP.")

version = sys.version_info
if version.major < 3:
    sys.exit(
        "Python2 n'est PLUS supporté depuis le 1er Janvier 2020, merci d'installer Python3"
    )

############################################################
# Exercice 1.1
#
# Tri selection
#


def triSelection(T):
    # À COMPLETER
    for i in range (len(T)):
        min = i
        for y in range (i,len(T)):
            if(T[y] < T[min]):
                min = y
        
        T[min], T[i]  = T[i], T[min]
        
    
    return T
    
            
            
            


############################################################
# Exercice 1.2
#
# randomPerm prend en paramètre un entier n et renvoie une
# permutation aléatoire de longueur n dont l'algorithme s'appuie
# sur le tri sélection
#


def randomPerm(n):
    T = [i + 1 for i in range(n)]
        
    for i in range (len(T)):
        indice = random.randint(i,n -1)
        
        T[indice], T[i]  = T[i], T[indice]
        
    return T


############################################################
# Exercice 1.3
#
# testeQueLaFonctionTrie prend en paramètre une fonction de
# tri f et l’applique sur des permutations aléatoires de
# taille i variant de 2 à 100 et vérifie que le résultat est
# un tableau trié
#

def testeQueLaFonctionTrie(f):

    # triee = [i + 1 for i in range(100)]
    # return res == triee
    for j in range(2, 100):
        a_tester = randomPerm(j)
        res = f(a_tester[:])
        if len(a_tester) != len(res):
            return False
        for i in range(j - 1):
            if res[i] > res[i + 1]:
                return False

    return True
    
    


############################################################
# Exercice 1.4
#
# randomTab prend des entiers n, a et b et renvoie un tableau
# aléatoire de taille n contenant des entiers compris entre
# les bornes a et b.
#


def randomTab(n, a, b):
    T = [0] * n
    for i in range (len(T)):
        T[i] = random.randint(a,b -1)

    return T


############################################################
# Exercice 1.5
#
# derangeUnPeu prend des entiers n, k et un booléen rev et
# effectue k échanges entre des positions aléatoires sur la
# liste des entiers de 1 à n si rev vaut False ou sur la
# liste des entiers n à 1 si rev vaut True.
#


def derangeUnPeu(n, k, rev):
    T = [n - i for i in range(n)] if rev else [i + 1 for i in range(n)]
    
    for z in range(0,k):
        echange1 = random.randint(0,n - 1)
        echange2 = random.randint(0,n - 1)
        
        T[echange1], T[echange2] = T[echange2], T[echange1]
    
    return T


############################################################
# Exercice 2.1
#
# Trois variantes du tri par insertion L échanges successifs,
# insertion directe à la bonne position, et avec recherche
# dichotomique de la position
#


def triInsertionEchange(T):
    for i in range(1, len(T)):
        j = i
        while j > 0 and T[j - 1] > T[j]:
            T[j - 1], T[j] = T[j], T[j - 1]
            j -= 1
    return T

def triInsertionRotation(T):
    for i in range(1, len(T)):
        valeur = T[i]
        j = i - 1
        while j >= 0 and T[j] > valeur:
            T[j + 1] = T[j]
            j -= 1
        T[j + 1] = valeur
    return T

def rechercheDichotomique(T, debut, fin, valeur):
    while debut <= fin:
        milieu = (debut + fin) // 2
        if T[milieu] == valeur:
            return milieu
        elif T[milieu] < valeur:
            debut = milieu + 1
        else:
            fin = milieu - 1
    return debut

def triInsertionRapide(T):
    for i in range(1, len(T)):
        valeur = T[i]
        position = rechercheDichotomique(T, 0, i - 1, valeur)
        for j in range(i - 1, position - 1, -1):
            T[j + 1] = T[j]
        T[position] = valeur
    return T





############################################################
# Exercice 2.2
#
# Tri fusion
#


def fusion(T1, T2):

    i = 0
    j = 0
    resultat = []

    while i < len(T1) and j < len(T2):
        if T1[i] < T2[j]:
            resultat.append(T1[i])
            i += 1
        else:
            resultat.append(T2[j])
            j += 1

    resultat.extend(T1[i:])
    resultat.extend(T2[j:])
    return resultat


def triFusion(T):

    if len(T) <= 1:
        return T

    milieu = len(T) // 2
    T1 = triFusion(T[:milieu])
    T2 = triFusion(T[milieu:])
    return fusion(T1, T2)

############################################################
# Exercice 2.3
#
# Tri à bulles
#


def triBulles(T):
    n = len(T)
    for i in range(n - 1):
        for j in range(0, n - i - 1):
            if T[j] > T[j + 1]:
                T[j], T[j + 1] = T[j + 1], T[j]
    return T

############################################################
# Exercice 3.1
#
# Trie par insertion le sous-tableau T[debut::gap] de T
#


def triInsertionPartiel(T, gap, debut):
    for i in range(debut + gap, len(T), gap):
        valeur = T[i]
        j = i - gap
        while j >= debut and T[j] > valeur:
            T[j + gap] = T[j]
            j -= gap
        T[j + gap] = valeur
    return T

############################################################
# Exercice 3.2
#
# Tri Shell
#


def triShell(T):
    espacements = [57, 23, 10, 4, 1]
    for espacement in espacements:
        for debut in range(espacement):
            triInsertionPartiel(T, espacement, debut)
    return T


##############################################################
#
# Mesure du temps
#


def mesure(algo, T):
    debut = clock()
    algo(T)
    return clock() - debut


def mesureMoyenne(algo, tableaux):
    return sum([mesure(algo, t[:]) for t in tableaux]) / len(tableaux)


couleurs = [
    "b",
    "g",
    "r",
    "m",
    "c",
    "k",
    "y",
    "#ff7f00",
    ".5",
    "#00ff7f",
    "#7f00ff",
    "#ff007f",
    "#7fff00",
    "#007fff",
]
marqueurs = [
    "o",
    "^",
    "s",
    "*",
    "+",
    "d",
    "x",
    "<",
    "h",
    ">",
    "1",
    "p",
    "2",
    "H",
    "3",
    "D",
    "4",
    "v",
]


def courbes(algos, tableaux, styleLigne="-"):
    x = [t[0] for t in tableaux]
    for i, algo in enumerate(algos):
        print("Mesures en cours pour %s..." % algo.__name__)
        y = [mesureMoyenne(algo, t[1]) for t in tableaux]
        plt.plot(
            x,
            y,
            color=couleurs[i % len(couleurs)],
            marker=marqueurs[i % len(marqueurs)],
            linestyle=styleLigne,
            label=algo.__name__,
        )


def affiche(titre):
    plt.xlabel("taille du tableau")
    plt.ylabel("temps d'execution")
    plt.legend(loc="upper left")
    plt.title(titre)
    plt.show()


def compareAlgos(algos, taille=1000, pas=100, ech=5):
    # taille = 1000 : taille maximale des tableaux à trier
    # pas = 100 : pas entre les tailles des tableaux à trier
    # ech = 5 : taille de l'échantillon pris pour faire la moyenne
    for tri in algos:
        if testeQueLaFonctionTrie(tri):
            print(tri.__name__ + ": OK")
        else:
            print(tri.__name__ + ": échoue")
    print()
    print("Comparaison à l'aide de randomPerm")
    tableaux = [[i, [randomPerm(i) for j in range(ech)]] for i in range(2, taille, pas)]
    courbes(algos, tableaux, styleLigne="-")
    affiche("Comparaison à l'aide de randomPerm")
    print()

    print("Comparaison à l'aide de randomTab")
    tableaux = [
        [i, [randomTab(i, 0, 1000000) for j in range(ech)]]
        for i in range(2, taille, pas)
    ]
    courbes(algos, tableaux, styleLigne="-")
    affiche("Comparaison à l'aide de randomTab")
    print()

    print("Comparaison à l'aide de derangeUnPeu (rev = True)")
    tableaux = [
        [i, [derangeUnPeu(i, 10, True) for j in range(ech)]]
        for i in range(2, taille, pas)
    ]
    courbes(algos, tableaux, styleLigne="-")
    affiche("Comparaison à l'aide de derangeUnPeu (rev = True)")
    print()

    print("Comparaison à l'aide de derangeUnPeu (rev = False)")
    tableaux = [
        [i, [derangeUnPeu(i, 10, False) for j in range(ech)]]
        for i in range(2, taille, pas)
    ]
    courbes(algos, tableaux, styleLigne="-")
    affiche("Comparaison à l'aide de derangeUnPeu (rev = False)")
    print()


def compareAlgosSurTableauxTries(algos, taille=20000, pas=1000, ech=10):
    print("Comparaison à l'aide de derangeUnPeu (rev = False)")
    tableaux = [
        [i, [derangeUnPeu(i, 10, False) for j in range(ech)]]
        for i in range(2, taille, pas)
    ]
    courbes(algos, tableaux, styleLigne="-")
    affiche("Comparaison à l'aide de derangeUnPeu (rev = False)")


##############################################################
#
# Main
#

if __name__ == "__main__":
    trisInsertion = [triInsertionEchange, triInsertionRotation, triInsertionRapide]
    trisLents = [triSelection, triBulles]

    sys.setrecursionlimit(4000)

    # Question 1.6

    print("Exercice 1")
    algos = [triSelection]
    compareAlgos(algos)

    
    # Question 2.1
    
    resultat_tri_echange = testeQueLaFonctionTrie(triInsertionEchange)
    if resultat_tri_echange:
        print("La fonction triInsertionEchange trie correctement.")
    else:
        print("La fonction triInsertionEchange ne trie pas correctement.")

    resultat_tri_rotation = testeQueLaFonctionTrie(triInsertionRotation)
    if resultat_tri_rotation:
        print("La fonction triInsertionRotation trie correctement.")
    else:
        print("La fonction triInsertionRotation ne trie pas correctement.")

    resultat_tri_rapide = testeQueLaFonctionTrie(triInsertionRapide)
    if resultat_tri_rapide:
        print("La fonction triInsertionRapide trie correctement.")
    else:
        print("La fonction triInsertionRapide ne trie pas correctement.")

    resultat_tri_fusion = testeQueLaFonctionTrie(triFusion)
    if resultat_tri_fusion:
        print("La fonction triFusion trie correctement.")
    else:
        print("La fonction triFusion ne trie pas correctement.")
        
    resultat_tri_bulles = testeQueLaFonctionTrie(triBulles)
    if resultat_tri_bulles:
        print("La fonction triBulles trie correctement.")
    else:
        print("La fonction triBulles ne trie pas correctement.")

    # Question 2.4

    print("Exercice 2")
    algos += trisInsertion + [triFusion, triBulles]
    compareAlgos(algos)

    ###################################################################
    ##### Commentez ici les résultats obtenus pour les différents #####
    ##### algorithmes sur les différents types de tableaux ############
    ###################################################################
    #On remarque que avec randomPerm, le temps d'execution de toute les fonctions sont assez éloigné, c'est a dire le temps d'execution par taille du tableau on a :
    # triBulles > triInsertionEchange > triSelection > triInsertionRotation > triInsertionRapide > triFusion
    # Le plus optimal est le triFusion qui demande le moins de comparaison
    #
    #On constate egalement que avec randomTab nous avons toujours le meme classement et triFusion reste le plus optimal, triSelection a une courbe qui est presque expodentiel.
    # triBulles > triInsertionEchange > triSelection > triInsertionRotation > triInsertionRapide > triFusion
    #
    #Pour le cas derangeUnPeu(rev = True), cette fois ci le classement change,
    # triIntersectionEchange > triBulles > triInsertionRotation > triInsertionRapide > triSelection
    #Le triInsertionEchange monte de facon expodentiel suivi par le triBulles de tres pres alors que triFusion est presque stable et il est également le plus optimal.
    #
    #Enfin avec derangeUnPeu(rev = False) on a triBulles qui est sous la forme expodentiel suivi de triSelection de tres pres alors que les autres tris sont tres stables et a peu pres tous un meme temps d'execution
    # triBulles > triSelection > triInsertionRapide > triFusion > triInsertionEchange > triInsertionRotation
    
    
    ###################################################################

    # Question 3.3

    print("Exercice 3")
    algos = [triShell]
    compareAlgos(algos)

    # Question 3.4

    print("Comparaisons de tous les algos")
    algos = trisInsertion + trisLents + [ triFusion, triShell ]
    compareAlgos(algos, taille=2000, pas=200)

    ###################################################################
    ##### Commentez ici les résultats obtenus pour les différents #####
    ##### algorithmes sur les différents types de tableaux ############
    ###################################################################
    # commentaires...
    ###################################################################

    # compare les tris fusions et Shell

    # print("Comparaisons des tris fusion et Shell")
    # algos = [ triFusion, triShell ]
    # compareAlgos(algos, taille=10000, pas=500)

    ###################################################################
    ##### Commentez ici les résultats obtenus pour les différents #####
    ##### algorithmes sur les différents types de tableaux ############
    ###################################################################
    # commentaires...
    ###################################################################

    # comparaison sur tableaux presque triés

    # print("\nComparaisons sur tableaux presque triés")
    # algos = trisInsertion + [ triFusion, triShell ]
    # compareAlgosSurTableauxTries (algos)

    ###################################################################
    ##### Commentez ici les résultats obtenus pour les différents #####
    ##### algorithmes sur les différents types de tableaux ############
    ###################################################################
    # commentaires...
    ###################################################################

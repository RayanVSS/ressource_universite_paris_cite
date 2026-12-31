from random import randint
from random import random
from math import sqrt
from os import system

#################################################
# Exercice 1
#################################################

def liste_prefixe (pref, L) : # a completer
  return []

def liste_prefixe_dicho (pref, L) : # a completer
  return []

def test_exo_1 (pref) :
  f = open("liste_mots")
  L = [ mot.strip() for mot in f ] 
  f.close()
  system("cat liste_mots | grep '^" + pref + "' > resultat")
  f = open("resultat")
  L0 = [ mot.strip() for mot in f ]
  f.close()
  L1 = liste_prefixe (pref, L)
  L.sort()
  L2 = liste_prefixe_dicho (pref, L)
  print (sorted(L0))
  print (sorted(L1))
  print (L2)


#################################################
# Exercice 2
#################################################

def insertion (arbre, x) : # a completer
  return arbre

def creation (liste) : # a completer
  return [], []

def hauteur (arbre) :
  if arbre == [] : return -1
  val, fg, fd, ht = arbre
  return 1 + max(hauteur(fg), hauteur(fd))

def test_exo_2 (n) :
  liste = [ random() for i in range(n) ]
  arbre, H = creation(liste)
  print (hauteur(arbre))
  print (arbre[-1])
  print (H[-1])


#################################################
# Exercice 3
#################################################

def distance (p, q) :
  return sqrt((p[0]-q[0])**2 + (p[1]-q[1])**2)

def distance_min_naive (L) :
  return min ( distance(p,q) for p in L for q in L if p!=q )

def tri_selon_x (L) : # a remplacer
  return sorted(L, key = lambda p : p[0])

def tri_selon_y (L) : 
  return sorted(L, key = lambda p : p[1])

def distance_min (L) : # a completer
  return 0

def distance_min_aux (Lx, Ly, debut, fin) : # a completer
  return 0

def test_exo_3 (n) :
  L = [ (random(), random()) for i in range(n) ] 
  print (distance_min_naive (L))
  print (distance_min (L))


#################################################
# Exercice 4
#################################################

def deux_sans_trois (E, F, G) :
  return []

def test_exo_4 (n) :
  E = sorted(list(set( randint(1, 10*n) for i in range(n) )))
  F = sorted(list(set( randint(1, 10*n) for i in range(n) )))

  print ([ x for x in E if x in F ])
  print (deux_sans_trois (E, F, []))
  print (deux_sans_trois (E, [], F))
  print (deux_sans_trois ([], E, F))

  print()

  print ([ x for x in E if x not in F ])
  print (deux_sans_trois (E, E, F))
  print (deux_sans_trois (E, F, E))
  print (deux_sans_trois (F, E, E))

  print()

  F = sorted(list(set( randint(15*n, 20*n) for i in range(n) )))
  G = sorted(list(set( randint(1, 20*n) for i in range(n) )))

  print([ x for x in G if x in E or x in F ])
  print(deux_sans_trois(E, F, G))

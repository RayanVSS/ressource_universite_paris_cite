#!/usr/bin/env python3


#
# A REMPLIR
#
def crible_eratosthene(n):
# calcule la table de booléens où la i-ème position est True
# si et seulement si i est un nombre premier.
    return [True]*(n+1)

def test_crible(n):
    c=crible_eratosthene(n)
    for i in range(len(c)):
        if c[i]:
           print(i, end= ' ')
    print()


#
# A REMPLIR
def somme_impairs(x) :
    renvoie = 0
    for i in range(x + 1):
        if i%2 == 1 :
            renvoie += i

    return renvoie

def test_somme(n):
    for x in range(1, n):
        if x % 2 == 0:
            if not(somme_impairs(x) == (x / 2) ** 2):
                return False
        else:
            if not(somme_impairs(x) == ((x + 1) / 2) ** 2):
                return False

    return True


# AJOUTER D'AUTRES TESTS
#  [valeur_x, resultat_attendu]
def testDataSomme() :
    """retourne un jeu de tests"""
    return [[0, 0], [3, 4], [24, 144], [-3, 0]]


#
# NE PAS MODIFIER
#
def testOp(op, data) :
	print('\n\n* Test function %s:' % op.__name__)
	score = 0
	ldata = len(data)
	for i, dt in enumerate(data) :
		print('** test %d/%d : ' % (i + 1, ldata), end='')
		x = dt[0]
		refr = dt[1]
		r = op(x)
		if r == refr :
			score+=1
			print('ok')
		else :
			print('ECHEC')
			print('    entree  : %s' % x)
			print('    calcule : %s' % r)
			print('    attendu : %s' % refr)
	print('** Score %d/%d' % (score, ldata))


if __name__ == '__main__':
        test_crible(50)
        testOp(somme_impairs, testDataSomme())

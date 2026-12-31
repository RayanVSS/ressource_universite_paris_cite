
def Exercice1(matrix):
    rows = len(matrix)
    cols = len(matrix[0])
    count = 0

    for i in range(1, rows - 1):
        for j in range(1, cols - 1):
            val = matrix[i][j]
            if (val >= max(matrix[i-1][j], matrix[i+1][j], matrix[i][j+1], matrix[i][j-1])):
                count += 1
    return count

# print(Exercice1([[1,4,9,1,4],[4,8,1,2,5],[4,1,3,4,6],[5,0,4,7,6],[2,4,9,1,5]]))

def Exercice2():
    def test():
        L=[1,2,3,4]
        L1=L
        L2=L[:] # ca fait une copy
        L1[1]=18
        L2[1]=20
        print(L)
        print(L1)
        print(L2)
        # L1 prend la meme casse mémoire que L et L2 fait un copy de L 
    test()

def Exercice3():
    def multiple(n):
        return [i for i in range(1, n+1) if (i % 5 == 0 or i % 7 == 0)]
    def multiple_l(l):
        return [i for i in l if (i % 5 == 0 or i % 7 == 0)]
    def zipping(l,m):
        return [(l[i], m[i]) for i in range(len(l))]
    def transpose(m):
        return [[m[j][i] for j in range(len(m))] for i in range(len(m[0]))]
    def tens(n):
        return [list(range(10*i, 10*(i+1))) for i in range(n)]
    def flatten(l1):
        return [i for s in l1 for i in s]
    def myqs(L):
           return myqs([x for x in L[1:] if x < L[0]]) + [L[0]] + myqs([x for x in L[1:] if x >= L[0]]) if L else []

    print("multiple(n)\n" , multiple(100))
    print("multiple_l(l)\n" ,  multiple_l([5, 4,5, 25, 28, 30, 35]))
    print("zipping(l, m)\n" , zipping([1, 2, 3, 4, 5], [5, 4,5, 25, 28, 30, 35]))
    print("transpose(m)\n" , transpose(([[1,2,3],[4,5,6]])))
    print("tens(n)\n" , tens(2))
    print("flatten(l1)\n" , flatten([[1,2,3],[4,5,6]]))
    print("myqs(L)\n" , myqs([5, 4,5, 25, 28, 30, 35]))
    
    
    
def Exercice4():
    def wuthout_e(l):
        return [i for i in l if 'e' not in i]
    def nstutter(s):
        return " ".join([str.split(s)[0]]+[str.split(s)[x] for x in range(1,len(str.split(s))) if str.split(s)[x-1]!=str.split(s)[x]])
        
        
    print("wuthout_e(l)\n" , wuthout_e(["hello", "world", "this", "is", "a", "test"]))
    print("nstutter(t)\n" , nstutter("this is is a test"))

def Exercice5():
    def prefixes(w, long_max):
        return [w[:i] for i in range(1, min(len(w), long_max) + 1)]

    def cube_prefixes(w):
        return True if w[:len(w) // 3] * 3 == w else False 

    def cube_prefixes2(w):
        for i in range(1, len(w) // 3 + 1):
            if w[:i] * 3 == w[:3 * i]:
                return True
        return False

    def no_cube(w):
        for i in range(len(w)):
            if cube_prefixes(w[i:]):
                return False
        return True

    print("prefixes(w, long_max)\n", prefixes("ababab", 4))
    print("cube_prefixes(w)\n", cube_prefixes("ababab"))
    print("no_cube(w)\n", no_cube("ababab"))
    
def Exercice6():
    def is_balanced(s):
        stack = []
        pairs = {')': '(', ']': '['}

        for char in s:
            if char in "([":  
                stack.append(char)
            elif char in ")]":  
                if not stack or stack.pop() != pairs[char]:  
                    return False
        return not stack  

    print("is_balanced('([aa](bb[]))')", is_balanced("([aa](bb[]))"))
    print("is_balanced('([aa)](bb[])')", is_balanced("([aa)](bb[])"))
    print("is_balanced('([aa](bb[])')", is_balanced("([aa](bb[])"))


def Exercice7():
    import sys

    L = []
    print("Taille initiale d'une liste vide:", sys.getsizeof(L), "octets")

    for i in range(50):  
        L.append(i)
        print(f"Ajout de {i}, Taille actuelle: {sys.getsizeof(L)} octets")

    print("Taille finale après ajout de 50 éléments:", sys.getsizeof(L), "octets")


def Exercice8():
    def generate_squares():
        n = 1
        while True:
            yield n ** 2
            n += 1

    for square in generate_squares():
        if square > 100:
            break
        print(square)


def Exercice9():
    N = 10**6  
    stars_list = ["*" * i for i in range(1, N + 1)]
    stars_gen_expr = ("*" * i for i in range(1, N + 1))
    def stars_generator():
        for i in range(1, N + 1):
            yield "*" * i # yield ca fait un return mais ca garde l'état de la fonction 
    stars_gen = stars_generator()


    print("Liste :", stars_list[:10])
    
    print("Expression génératrice:", [next(stars_gen_expr) for _ in range(10)])
    
    stars_gen = stars_generator()
    print("Fonction génératrice :", [next(stars_gen) for _ in range(10)])


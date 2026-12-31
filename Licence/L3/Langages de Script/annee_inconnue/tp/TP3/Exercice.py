import random
import time


def Exercice1():
    def same_element(l1,l2):
        return set(l1) == set(l2)
    
    def letters():
        return set(input("Enter a word: ").lower())
    
    def to_list(s):
        return sorted(list(s))
    
    def even(s):
        return {x for x in s if x % 2 == 0}
        
    l1 = [1,2,3,4,5]
    l2 = [5,4,3,2,1]
    l3 = [1,2,3,4,5,6]
    
    print("l1=",l1 ," l2=",l2 ," rep=", same_element(l1,l2))
    print("l1=",l1 ," l3=",l3 ," rep=", same_element(l1,l3))
    
    print(letters())
    
    print(to_list("54321"))
    print(even(l1))


def Exercice2():
    def list_to_dict(l):
        return {i:l[i] for i in range(0,len(l))}
    
    def chars(w):
        return {c:w.count(c) for c in w}
    
    def print_dict(d):
        for k,v in d.items():
            print(k," ",v)
            
    def merge(d1, d2):
        return {k: (d1[k], d2[k]) for k in d1 if k in d2}
         
    def inverse(d):
        if len(set(d.values())) < len(d):
            return dict()
        return {v:k for k,v in d.items()}
    
    d1 = {"r": 0.56,  "t ": 0.78,  "i": 0.23,  "u ": 0.35}
    d2 = {"i": 5,  "v ": 89,  "p ": 65,  "t ": 21,  "b ": 55}
    
    print(list_to_dict(["a","b","c","d","e"]))
    print_dict(chars("abracadabra"))
    print(merge(d1, d2))
    print(inverse(d1))

    
def Exercice3():
    def Graphe(S,L):
        return {s:{v for u,v in L if u == s} for s in S}  
    
    def PrintG(D):
        for k,v in D.items():
            print(k," ",v)
            
    def DFS(D):
        pile = []
        Marquage = []
        pile.append(list(D.keys())[0])
        while pile:
            s = pile.pop()
            if s not in Marquage:
                Marquage.append(s)
                for v in D[s]:
                    pile.append(v)
        return Marquage
        
        
    S = ["A","B","C","D"]
    L = [("A","B"),("A","C"),("B","C"),("C","D")]
    print("Liste d'adjacence: ", Graphe(S,L))
    PrintG(Graphe(S,L))
    print("DFS: ", DFS(Graphe(S,L)))

def Exercice4():
    def init_table(n):
        return [None]*n

    def add_elt(x,n,t):
        if (t[x%n] == None):
            t[x%n] = x
            return True
        for i in range(1,n):
            if (t[(x+i)%n] == None):
                t[(x+i)%n] = x
                return True
        return False

    def in_table(x,n,t):
        while (t[x%n] != None): 
            if t[x%n] == x :
                return True
            x = (x+1)%n
        return False
            
    def test_hash(n,l):
        table = init_table(n)
        for x in l:
            if add_elt(x,n,table) == False:
                return False
        return True
    
    def test_set(l):
        s = set()
        for x in l:
            s.add(x)
        for x in l:
            if x not in s:
                return False
        return True   
    
    
    def hash_benchmark(k, m, n):
        l = [random.randint(0, m)] * k
        start_time = time.time()
        test_hash(n, l)
        hash_time = time.time() - start_time
        start_time = time.time()
        test_set(l)
        set_time = time.time() - start_time
        
        print(f"test_hash: {hash_time} seconds")
        print(f"test_set: {set_time} seconds")
        
    def suppr(x, n, t):
        p = x % n
        for i in range(n):
            idx = (p + i) % n
            if t[idx] is None:
                return False
            if t[idx] == x:
                t[idx] = None
                return True
        return False  
        
    table = init_table(10)  
    print("add_elt(5,10,table)=",add_elt(5,10,table))
    print("add_elt(15,10,table)=",add_elt(15,10,table))#####
    
    print("in_table(5,10,table)=",in_table(5,10,table))
    print("in_table(15,10,table)=",in_table(15,10,table))
    
    print("test_hash(10,[5,15,25,35,45,55,65,75,85,95])=",test_hash(10,[5,15,25,35,45,55,65,75,85,95]))
    print("test_hash(10,[5,15,25,35,45,55,65,75,85,95])=",test_hash(5,[5,15,25,35,45,55,65,75,85,95]))

    print("test_set([5,15,25,35,45,55,65,75,85,95])=",test_set([5,15,25,35,45,55,65,75,85,95]))
    print("test_set([5,15,25,35,45,55,65,75,85,95])=",test_set([5,15,25,35,45,55,65,75,85,95]))
    
    hash_benchmark(5,60,10)
    
    print("suppr(5,10,table)=",suppr(5,10,table))
    print("suppr(9,10,table)=",suppr(9,10,table))

    
print("#####Exercice1#####\n")
Exercice1()
print("\n#####Exercice2#####\n")
Exercice2() 
print("\n#####Exercice3#####\n")
Exercice3()
print("\n#####Exercice4#####\n")
Exercice4()

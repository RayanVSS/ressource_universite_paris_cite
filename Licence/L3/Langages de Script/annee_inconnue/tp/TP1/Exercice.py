#!/usr/bin/env python3 
#Exercice 2
def Ex2():
    #1
    print("\nQuestion 1")
    print(3 / 4)  # Division classique,  0.75 (type float)
    print(4 / 2)  # Division classique,  2.0 (type float)
    
    print(3 // 4)  # Division entière,  0 (type int)
    print(4 // 2)  # Division entière,  2 (type int)
    
    print(type(3 / 4))  #  <class 'float'>
    print(type(3 // 4))  #  <class 'int'>
    
    #2
    print("\nQuestion 2")
    z = 3j + 1
    print(z)  # Résultat : (1+3j)
    print(type(z))  # Résultat : <class 'complex'>
    
    #3
    print("\nQuestion 3")
    print(1j**2)  # Résultat : (-1+0j), car j^2 = -1
    
    z = 1 + 2j
    print(z.imag)  # Résultat : 2.0 (partie imaginaire)
    print(z.real)  # Résultat : 1.0 (partie réelle)
    
#Exercice 3
def Ex3():
    #1
    print("\nQuestion 1")
    resultat = (19875 + 77569) % 7 # il faut les parrentèse 
    print("Résultat :", resultat)

    #2
    print("\nQuestion 2")
    resultat = 32 + 56 / 9 * abs(-1 / 4) #abs pour les valeur absolue
    print("Résultat :", resultat)
    
def Ex4():
    #1
    print("\nQuestion 1")
    print(hex(30))  #  '0x1e',  pour les hexadécimaux
    print(oct(30))  #  '0o36', pour les octaux
    print(bin(30))  #  '0b11110', pour les binaires

    #2
    print("\nQuestion 2")

    print(int("101",2)) # 5
    print(int("101",8)) # 65
    print(int("101",10)) # 101
    print(int("101", 16)) # 257
    print(int("101")) # 101

    #3
    print("\nQuestion 3")
    print(hex(int("111001", 2)))

    #4
    print("\nQuestion 4")
    input = input("Veuillez entrer un entier : ")
    try:
        number = int(input)  # c'est une  chaîne de caractères de base
        print(f"Le double de {number} est {2 * number}.")
    except ValueError:
        print("Erreur : entrer un entier .")

def Ex5():
    #1
    print("\nQuestion 1")
    h = "Hello"
    w = "World"
    hw = h + " " + w 
    print(hw+ "!")


    #2
    print("\nQuestion 2")
    print(">>> hw \n'Hello World'\n>>> print(hw)\nHello World")
    #il y n'y a pas les ' ' avec print(hw)

    #3
    print("\nQuestion 3")
    print(h+2*(h+2*w)) #HelloHelloWorldWorldHelloWorldWorld

def Ex6():
    #1
    print("\nQuestion 1")
    poeme_triple = '''Dans le vieil étang,
    Une grenouille saute,
    Bruit dans l’eau.'''
    print(poeme_triple)

    poeme_simple = 'Dans le vieil étang,\nUne grenouille saute,\nBruit dans l’eau.'
    print(poeme_simple)

    #2
    print("\nQuestion 2")
    chaine_speciale = "Les chaînes sont entourées par \" ou ’\nLe caractère spécial \\n représente un retour à la ligne"
    print(chaine_speciale)

def Ex7():
    #1
    str = "Bonjour tout le monde"
    print(len(str)) # 21
    print("e" in "hello") #true 
    print("E" in "hello") #false 
    print("ell" in "hello") #true  
    print("hl" in "hello") #false

    
def Ex8():
    #1
    print("\nQuestion 1")
    s = '0123456789'
    print(s[4]) # 4
    print(s[-4]) # 6
    print(s[:4]) # 0123 
    print(s[-4:]) # 6789 
    print(s[:]) # 0123456789
    print(s[:4] + s[4:]) # 0123456789
    
    #2
    print("\nQuestion 2")
    print(s[::2]) 
    print(s[::-1]) 
    print(s[::-2])



def Ex9():
    x=5
    y=10
    z=15
    expr1 = x == y == z
    expr2 = x == 17 or x == 42
    expr3 = x > 5 or y > 5
    expr4 = True
    
    expr1bis = x == y and x == z and y == z
    expr2bis = x == 17 or (x != 17 and x == 42)
    expr3bis = x > 5 or (x <= 5 and y > 5)
    expr4bis = not (x > 3 and x == 5) or not (x < 5 or x > 5)
    
    print(expr1, expr1bis)
    print(expr2, expr2bis)
    print(expr3, expr3bis)
    print(expr4, expr4bis)
    
def Ex10():
    n = int(input("Entrez un entier : "))
    if n > 0:
        print("positif")
    elif n < 0:
        print("négatif")
    else:
        print("zéro")

def Ex11():
    s = "Hello, World!"
    for c in s:
        if c in "aeiouAEIOU":
            print(c)

def Ex12():
    # Code 1
    for x in range(0, 10):
        print(x)

    # Code 2
    for x in range(0, 10, 3):
        print(x)

    # Code 3
    for x in range(9, -1, -1):
        print(x)
    
    # range permet de générer une séquence de nombres entiers en fonction des itération
    
def Ex13():
    n = int(input("Entrez un entier : "))
    somme = sum(range(0, 2 * n, 2))
    print("La somme des n premiers nombres pairs est :", somme)

def Ex14():
    n = int(input("Entrez un entier : "))
    for i in range(1, n + 1):
        print("*" * i)
        
def Ex15():
    p = int(input("entier positif: "))
    while p != 1:
        print(p)
        if p % 2 == 0:
            p //= 2
        else:
            p = 3 * p + 1
    print(p)

def Ex16():
    def count_blanks(s):
        return s.count(" ")

    def is_palindrome(s):
        return s == s[::-1]

    def count(s, o):
        return sum(1 for i in range(len(s) - len(o) + 1) if s[i:i + len(o)] == o)

    print(count_blanks("Hello World !"))  
    print(is_palindrome("radar"))       
    print(count("aljjsdfajajjjj", "jj")) 

def Ex17():
    import time

    def count(s, o):
        return sum(1 for i in range(len(s) - len(o) + 1) if s[i:i + len(o)] == o)

    s = "Speedy Gonzales" * 10000
    o = "ee"

    start = time.process_time()
    count(s, o)
    end = time.process_time()
    print("Temps (fonction personnalisée) :", end - start)

    start = time.process_time()
    s.count(o)
    end = time.process_time()
    print("Temps (méthode native) :", end - start)



def main():
    Ex2()
    Ex3()
    Ex4()
    Ex5()
    Ex6()
    Ex7()
    Ex8()
    Ex9()
    Ex10()
    Ex11()
    Ex12()
    Ex13()
    Ex14()
    Ex15()
    Ex16()
    Ex17()


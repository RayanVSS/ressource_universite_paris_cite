import random
import string

"""

Liste des exeption:

AssertionError:    | raised when the assert statement fails.
EOFError:          | raised when the input() function meets the end-of-file condition.
AttributeError:    | raised when the attribute assignment or reference fails.
TabError:          | raised when the indentations consist of inconsistent tabs or spaces. 
ImportError:       | raised when importing the module fails. 
IndexError:        | occurs when the index of a sequence is out of range
KeyboardInterrupt: | raised when the user inputs interrupt keys (Ctrl + C or Delete).
RuntimeError:      | occurs when an error does not fall into any category. 
NameError:         | raised when a variable is not found in the local or global scope. 
MemoryError:       | raised when programs run out of memory. 
ValueError:        | occurs when the operation or function receives an argument with the right type but the wrong value. 
ZeroDivisionError: | raised when you divide a value or variable with zero. 
SyntaxError:       | raised by the parser when the Python syntax is wrong. 
IndentationError:  | occurs when there is a wrong indentation.
SystemError:       | raised when the interpreter detects an internal error.

"""
def Exercice1():
    def Deviner(k):
        n = random.randint(0, k)
        print(f"Devinez un nombre entre 0 et {k}")
        try:
            while True:
                try:
                    guess = int(input("votre proposition: "))
                    if guess > n:
                        print("nombre trop grand.")
                    elif guess < n:
                        print("nombre trop petit.")
                    else:
                        print("bravo !")
                        break
                except ValueError:
                    print("Proposez uniquement des nombres entiers")
        except KeyboardInterrupt:
            print(f"\nLe numéro à deviner était {n}")
        finally:
            print("Au revoir")
        
    Deviner(50)

def Exercice2():
    def frequence(nomfich):
        with open(nomfich, "r") as f:
            freq = {}
            for ligne in f : 
                for mot in ligne.split():
                    mot = mot.strip(string.punctuation)
                    mot = mot.lower()
                    if mot in freq:
                        freq[mot] += 1
                    else:
                        freq[mot] = 1
            print("les 5 mots les plus fréquents sont:")
            for i in range(5):
                maxk = max(freq, key=freq.get)
                print(f"{maxk} : {freq[maxk]}")
                del freq[maxk]
    
    print("frequence(proust2.txt):")
    frequence("proust2.txt")
    print("\n")
    print("frequence(proust.txt):")
    frequence("proust.txt")
    

def Exercice3():
    def frequence(nomfich,n=5):
        with open(nomfich, "r") as f:
            freq = {}
            for ligne in f :
                for mot in ligne.lower().strip(string.punctuation).split():
                    if len(mot) > n and mot.isalpha :
                        if mot in freq:
                            freq[mot] += 1
                        else:
                            freq[mot] = 1
            print("les 5 mots les plus fréquents sont:")
            for i in range(5):
                maxk = max(freq, key=freq.get)
                print(f"{maxk} : {freq[maxk]}")
                del freq[maxk]
    
    print("frequence(proust2.txt):")
    frequence("proust2.txt",6)
    print("\n")
    print("frequence(proust.txt):")
    frequence("proust.txt",6)    
     
    
def Exercice4():
    def correcteur(nomdico,fichtexte):
        with open(fichtexte, "r") as text:
            with open(nomdico, "r") as dico:
                nomfichier = fichtexte.split(".")[0] + "_corrige.txt"
                with open(nomfichier, "w") as corrige:
                    dico = dico.read().split()
                    for ligne in text:
                        for mot in ligne.split():
                            if mot.lower().strip(string.punctuation) not in dico:
                                corrige.write(f"**{mot}** ")
                            else:
                                corrige.write(f"{mot} ")
                        corrige.write("\n")        
    
    correcteur("dico_light.txt","text.txt")         
        


if __name__ == "__main__":
    Exercice4()
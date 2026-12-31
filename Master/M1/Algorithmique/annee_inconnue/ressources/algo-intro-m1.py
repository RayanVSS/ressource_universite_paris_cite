
# calcul de la sous-somme maximale (ie la somme max correspondant a un sous-tableau)
# issu de "Pearls of programming", J. Bentley.


def algo1(T) : 
    maxsofar = 0    
    for i in range(len(T)) :
        for j in range(i,len(T)) :
            sum = 0
            for k in range(i,j+1) :
                sum += T[k]
            maxsofar = max(maxsofar,sum)
    return maxsofar


def algo2(T) : 
    maxsofar = 0    
    for i in range(len(T)) :
        sum = 0
        for j in range(i,len(T)) :
            sum += T[j]
            maxsofar = max(maxsofar,sum)
    return maxsofar


def algo3(T) :
    cumarr = [0 for i in range(len(T)+1)] # cree un tableau de taille len(T)+1
    # NB:   T[-1] designe le dernier element du tableau T.
    # donc cumar[-1] = cumarr[len(T)] = 0 
    for i in range(0,len(T)) :
        cumarr[i] = cumarr[i-1]+T[i]
    maxsofar = 0    
    for i in range(len(T)) :
        for j in range(i,len(T)) :
            sum = cumarr[j] - cumarr[i-1]
            maxsofar = max(maxsofar,sum)
    return maxsofar


def algo4b(T,l,u) :
    if (l>u) : return 0
    if (l==u) : return max(0,T[l])
    m = (l+u)/2
    lmax = 0
    sum =0
    for i in range(l,m+1)[::-1] : 
        sum += T[i]
        lmax = max(lmax,sum)
    rmax = 0 
    sum = 0
    for i in range(m+1,u+1) : 
        sum += T[i]
        rmax = max(rmax,sum)
    return max(lmax+rmax, algo4b(T,l,m),algo4b(T,m+1,u))
    
def algo4(T) : 
    return algo4b(T,0,len(T)-1)

def algo5(T) :
    maxsofar = 0
    maxendinghere = 0
    for i in range(0,len(T)) :
        maxendinghere = max(maxendinghere + T[i],0)
        maxsofar = max(maxsofar,maxendinghere)
    return maxsofar


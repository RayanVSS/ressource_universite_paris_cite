struct noeud {
  int val;           // etiquette
  struct noeud *g;   // sous arbre gauche
  struct noeud *d;   // sous arbre droit
};

typedef struct noeud *arbre;


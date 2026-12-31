import java.util.*;

public class ListSort {

    /* Insertion dans une liste triée
     * Entrée : un entier, x
     * Entrée : une liste d'entiers triée, list
     * Sortie : une liste triée contenant x et tous les éléments de list 
     */
    public static LinkedList<Integer> inserer (int x, LinkedList<Integer> list) {
        if (list.isEmpty() || x <= list.getFirst()) {
            list.addFirst(x);
            return list;
        }
        int y = list.removeFirst();
        list = inserer(x, list);
        list.addFirst(y);
        return list;
    }
    
    /* Tri par ordre croissant d'une liste d'entiers
     * Entrée : une liste d'entiers
     * Sortie : la liste triée
     */
    public static LinkedList<Integer> trier (LinkedList<Integer> list) {
        if (list.size() <= 1) {
            return list;
        }
        int tete = list.removeFirst();
        list = trier(list);
        return inserer(tete, list);
    }

    public static void main(String[] args) {
        Random gen = new Random();
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < 10; i++) {
            list.add(gen.nextInt(100));
        }
        System.out.println(list);
        System.out.println(trier(list));
    }

}

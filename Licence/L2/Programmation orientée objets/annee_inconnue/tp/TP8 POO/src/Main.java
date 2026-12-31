public class Main {

    /*
    * Exercice 1
    * 1/La difference entre une exception checked et unchecked
    *   L'exception unchecked renvoie une erreur fatal, ne sont pas soumises à une vérification à la compilation
    *  et il incombe au programmeur de les traiter de manière appropriée à l'exécution. Alors que
    * l'exception checked sont du a des problemes péripherique et vérifiées sont vérifiées à la compilation,
    *  et le compilateur impose leur traitement ou leur déclaration
    *
    *2/ NullPointerExeption est Unchecked
    *   ArrayIndexOutOfBoundsExeption est Unckecked
    *   IOExeption est Checked
    *
    *3/ En résumé, l'ajout d'une instruction throws dans la signature d'une méthode avec des exceptions
    * vérifiées oblige le code appelant à gérer ces exceptions, tandis que pour les exceptions
    *  non vérifiées, la gestion est facultative, mais la déclaration peut aider à la documentation et
    * à la compréhension du code.
    *
    * 4/ Donc, le code dans le bloc catch (marqué comme {3} dans votre notation) sera exécuté seulement
    * si une exception du type spécifié survient dans le bloc try. Si aucune exception n'est levée,
    * le code dans le bloc catch ne sera pas exécuté.
    * */

}
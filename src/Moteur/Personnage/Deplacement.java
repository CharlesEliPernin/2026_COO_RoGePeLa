package Moteur.Personnage;

public class Deplacement {

    public static boolean deplacementPossible(int x, int y, ListeElements elements){
        boolean possible = true;
        for (Element elt : elements.getElements()){
            // Si on est dans l'element alors le deplacement est pas possible et on le met a "non est dandans" soit false

            possible = possible && !elt.estDedans(x,y);
        }

        return possible;
    }



}

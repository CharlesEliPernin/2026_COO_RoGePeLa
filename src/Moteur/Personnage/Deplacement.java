package Moteur.Personnage;

public class Deplacement {

    public static int deplacementPossible(int x, int y, ListeElements elements, String pos, int taille) {
        int result = taille;
        int xSuivant = x;
        int ySuivant = y;
        switch (pos) {
            case "haut":
                ySuivant -= taille;
                break;
            case "bas":
                ySuivant += taille;
                break;
            case "gauche":
                xSuivant -= taille;
                break;
            case "droite":
                xSuivant += taille;
        }
        for (Element elt : elements.getElements()) {
            // Si on est dans l'element alors le deplacement est pas possible et on le met a "non est dandans" soit false
            if (elt.estDedans(xSuivant, ySuivant)) {
                switch (pos) {
                    case "haut":
                        result -= y - elt.getCouples()[1].getY();
                    case "bas":
                        result += y - elt.getCouples()[1].getY();
                    case "gauche":
                        result -= x - elt.getCouples()[1].getX();
                    case "droite":
                        result += x - elt.getCouples()[1].getX();
                }
            }

        }

        return result;
    }


}

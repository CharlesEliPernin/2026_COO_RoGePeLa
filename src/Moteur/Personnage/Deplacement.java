package Moteur.Personnage;

public class Deplacement {

    public static int deplacementPossible(int x, int y, ListeElements elements, String pos, int taille) {
        int result = taille;
        for (Element elt : elements.getElements()) {
            int distance;

            switch (pos) {

                case "droite":

                    if (y + taille > elt.getCouples()[0].getY() && y < elt.getCouples()[1].getY()) {
                        distance = elt.getCouples()[0].getX() - (x + taille);
                        if (distance >= 0) {
                            result = Math.min(result, distance);
                        }
                    }
                    break;

                case "gauche":

                    if (y + taille > elt.getCouples()[0].getY() && y < elt.getCouples()[1].getY()) {
                        distance = x - elt.getCouples()[1].getX();
                        if (distance >= 0) {
                            result = Math.min(result, distance);
                        }
                    }
                    break;

                case "bas":

                    if (x + taille > elt.getCouples()[0].getX() && x < elt.getCouples()[1].getX()) {
                        distance = elt.getCouples()[0].getY() - (y + taille);
                        if (distance >= 0) {
                            result = Math.min(result, distance);
                        }
                    }
                    break;

                case "haut":

                    if (x + taille > elt.getCouples()[0].getX() && x < elt.getCouples()[1].getX()) {
                        distance = y - elt.getCouples()[1].getY();
                        if (distance >= 0) {
                            result = Math.min(result, distance);
                        }
                    }
                    break;
            }
        }

        return result;
    }


}

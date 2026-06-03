package Moteur.ZeldiabloJeu.Modele;

public class Deplacement {

    /**
     * Retourne la distance maximale en pixels qu'on peut avancer dans une direction
     * sans entrer en collision avec les obstacles
     * @param v personnage
     * @param elements liste des obstacles
     * @param direction direction du déplacement ("droite", "gauche", "haut", "bas")
     * @param taille taille de l'entité
     * @return nombre de pixels qu'on peut avancer au maximum
     */
    public static int deplacementPossible(Vivant v, ListeElements elements, String direction, int taille) {
        int x = v.getX();
        int y = v.getY();
        int distanceMax = taille/2;
        switch (direction) {
            case "droite":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers la droite
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x + i, y, taille)) {
                            Contact.contact(elt, v);
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                        }
                    }
                }
                break;

            case "gauche":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers la gauche
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x - i, y, taille)) {
                            Contact.contact(elt, v);
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                        }
                    }
                }
                break;

            case "bas":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers le bas
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x, y + i, taille)) {
                            Contact.contact(elt, v);
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                        }
                    }
                }
                break;

            case "haut":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers le haut
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x, y - i, taille)) {
                            Contact.contact(elt, v);
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                        }
                    }
                }
                break;
        }

        return distanceMax;
    }
}
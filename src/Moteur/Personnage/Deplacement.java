package Moteur.Personnage;

public class Deplacement {

    /**
     * Retourne la distance maximale en pixels qu'on peut avancer dans une direction
     * sans entrer en collision avec les obstacles
     * @param x position X actuelle
     * @param y position Y actuelle
     * @param elements liste des obstacles
     * @param direction direction du déplacement ("droite", "gauche", "haut", "bas")
     * @param largeur largeur de l'entité
     * @param hauteur hauteur de l'entité
     * @return nombre de pixels qu'on peut avancer au maximum
     */
    public static int deplacementPossible(Personnage p, ListeElements elements, String direction, int largeur, int hauteur) {
        int x = p.getX();
        int y = p.getY();
        int distanceMax = largeur;
        switch (direction) {
            case "droite":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers la droite
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x + i, y, largeur, hauteur)) {
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                            Contact.contact(elt, p);
                        }
                    }
                }
                break;

            case "gauche":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers la gauche
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x - i, y, largeur, hauteur)) {
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                            Contact.contact(elt, p);
                        }
                    }
                }
                break;

            case "bas":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers le bas
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x, y + i, largeur, hauteur)) {
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                            Contact.contact(elt, p);
                        }
                    }
                }
                break;

            case "haut":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers le haut
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x, y - i, largeur, hauteur)) {
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                            Contact.contact(elt, p);
                        }
                    }
                }
                break;
        }

        return distanceMax;
    }
}
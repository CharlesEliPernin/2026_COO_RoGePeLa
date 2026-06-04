package Moteur.ZeldiabloJeu.Modele.Iteration1;

import Moteur.ZeldiabloJeu.Modele.Iteration2.Contact;
import Moteur.ZeldiabloJeu.Modele.Iteration2.Vivant;

public class Deplacement {

    /**
     * Retourne la distance maximale en pixels qu'on peut avancer dans une direction
     * sans entrer en collision avec les obstacles
     * @param v         personnage
     * @param elements  liste des obstacles
     * @param direction direction du déplacement ("droite", "gauche", "haut", "bas")
     * @param taille    taille de l'entité
     * @return nombre de pixels qu'on peut avancer au maximum
     */
    public static int deplacementPossible(Vivant v, ListeElements elements, String direction, int taille) {
        int x = v.getX1();
        int y = v.getY1();
        int distanceMax = taille /2;

        for (Element elt : elements.getElements()) {
        switch (direction) {
            case "droite":

                    // Teste en avançant pixel par pixel vers la droite
                    if(elt != v){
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

                    // Teste en avançant pixel par pixel vers la gauche
                    if(elt != v){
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

                    // Teste en avançant pixel par pixel vers le bas
                    if(elt != v){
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

                    // Teste en avançant pixel par pixel vers le haut
                    if(elt != v){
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

        }

        return distanceMax;
    }





}
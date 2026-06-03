package Moteur.ZeldiabloJeu.Modele;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.DessinPerso;
import Moteur.moteurJeu.DessinJeu;

public class Deplacement {

    /**
     * Retourne la distance maximale en pixels qu'on peut avancer dans une direction
     * sans entrer en collision avec les obstacles
     *
     * @param v         personnage
     * @param elements  liste des obstacles
     * @param direction direction du déplacement ("droite", "gauche", "haut", "bas")
     * @param taille    taille de l'entité
     * @return nombre de pixels qu'on peut avancer au maximum
     */
    public static int deplacementPossible(Vivant v, ListeElements elements, String direction, int taille) {
        int x = v.getX();
        int y = v.getY();
        int distanceMax = taille / 2;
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

    public static int deplacementVersMur(Monstre m, Personnage p, ListeElements elements, String direction, int taille) {
        int x = m.getX();
        int y = m.getY();
        int distanceMax = MainPerso.WIDTH;
        switch (direction) {
            case "droite":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers la droite
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x + i, y, taille) || ( i == p.getX())) {
                            if (!elt.estTraversable()){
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
                        if (elt.estDedans(x - i, y, taille) || ( i == p.getCouples()[1].getX()))
                            if (!elt.estTraversable()) {
                                distanceMax = i - 1;
                                break;
                            }
                    }
                }

                break;

            case "bas":
                for (Element elt : elements.getElements()) {
                    // Teste en avançant pixel par pixel vers le bas
                    for (int i = 1; i <= distanceMax; i++) {
                        if (elt.estDedans(x, y + i, taille) || ( i == p.getY())) {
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
                        if (elt.estDedans(x, y - i, taille) || ( i == p.getCouples()[1].getY())) {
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


    public static String allerVers(Couple c, Monstre m){
        String res = "";
        if(c.getX() == m.getX() && c.getY() > m.getY()){
            res = "bas";
        }else if(c.getX() == m.getX() && c.getY() < m.getY()){
            res = "haut";
        }else if(c.getX() > m.getX() && c.getY() == m.getY()){
            res = "droite";
        }else if(c.getX() < m.getX() && c.getY() == m.getY()){
            res = "gauche";
        }
        return res;
    }



}
package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.*;

public class GenererCasePiege {
    public static ListeElements genererCasePiege(int nbCases, ListeElements totalElements, Element perso) {
        ListeElements elements = new ListeElements();

        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }
        elements2.ajouterElement(perso);
        boolean possible = false;
        for (int i = 0; i < nbCases; i++) {
            possible = false;
            int x1 = 0, y1 = 0, x2 = 0, y2 = 0;
            while (!possible) {
                possible = true;
                x1 = (int) (Math.random() * (MainPerso.WIDTH - 20));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT - 20));
                x2 = x1 + 20;
                y2 = y1 + 20;

                for (Element elt : elements2.getElements()) {
                    if (elt.estDedans(x1, y1, Personnage.TAILLE_PERSO) || elt.estDedans(x2, y2, Personnage.TAILLE_PERSO)) {
                        possible = false;
                        break;
                    }
                }
            }

            CasePiegee casePiegee = new CasePiegee(new Couple(x1, y1), new Couple(x2, y2));
                elements.ajouterElement(casePiegee);
                elements2.ajouterElement(casePiegee);


        }
        return elements;
    }
}

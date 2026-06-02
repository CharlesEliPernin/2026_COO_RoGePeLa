package Moteur.Personnage;

import Moteur.MainPerso;

public class GenererCasePiege {
    public static ListeElements genererCasePiege(int nbMonstre,ListeElements totalElements,Element perso) {
        ListeElements elements = new ListeElements();

        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }
        elements2.ajouterElement(perso);
        boolean possible = false;
        for (int i = 0; i < nbMonstre; i++) {
            possible = false;
            int x1 = 0, y1 = 0, x2 = 0, y2 = 0;
            while (!possible) {
                possible = true;
                x1 = (int) (Math.random() * (MainPerso.WIDTH - Monstre.TAILLE_MONSTRE[0]));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT - Monstre.TAILLE_MONSTRE[1]));
                x2 = x1 + 20;
                y2 = y1 + 20;

                for (Element elt : elements2.getElements()) {
                    if (elt.estDedans(x1, y1, 20, 20) || elt.estDedans(x2, y2, 20, 20)) {
                        possible = false;
                        break;
                    }
                }
            }

            CasePiegee casePiegee = new CasePiegee(new Couple(x1, y1), new Couple(x2, y2));
                elements.ajouterElement(casePiegee);
                elements2.ajouterElement(casePiegee);
                System.out.println(x1 + " " + y1 + " " + x2 + " " + y2);

        }
        return elements;
    }
}

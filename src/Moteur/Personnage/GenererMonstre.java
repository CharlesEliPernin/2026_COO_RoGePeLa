package Moteur.Personnage;

import Moteur.MainPerso;

/**
 * classe qui permet de generer un monstre
 */
public class GenererMonstre {

    /**
     * methode qui permet de generer un monstre
     * @param nbMonstre nombre de monstre a generer
     * @param totalElements liste des elements du jeu
     * @param perso personnage du jeu
     * @return liste des elements du jeu avec les monstres
     */
    public static ListeElements genererMonstre(int nbMonstre,ListeElements totalElements,Element perso){
        ListeElements elements = new ListeElements();

        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }
        elements2.ajouterElement(perso);
        boolean possible = false;
        for (int i = 0; i < nbMonstre; i++) {
            possible = false;
            int x1=0,y1=0,x2=0,y2=0;
            while (! possible) {
                possible = true;
                x1 = (int) (Math.random() * (MainPerso.WIDTH-Monstre.TAILLE_MONSTRE[0]));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT-Monstre.TAILLE_MONSTRE[1]));
                x2 = x1 + Monstre.TAILLE_MONSTRE[0];
                y2 = y1 + Monstre.TAILLE_MONSTRE[1];

                for (Element elt : elements2.getElements()) {
                    if (elt.estDedans(x1, y1, Monstre.TAILLE_MONSTRE[0], Monstre.TAILLE_MONSTRE[1]) || elt.estDedans(x2, y2, Monstre.TAILLE_MONSTRE[0], Monstre.TAILLE_MONSTRE[1]) ) {
                        possible = false;
                        break;
                    }
                }
            }

            Monstre m = new Monstre(new Couple(x1,y1),new Couple(x2,y2));
            elements.ajouterElement(m);
            elements2.ajouterElement(m);
            System.out.println(x1 + " " + y1 + " " + x2 + " " + y2);

        }


        return elements;
    }
}

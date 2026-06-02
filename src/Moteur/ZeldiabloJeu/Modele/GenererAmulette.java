package Moteur.ZeldiabloJeu.Modele;

import Moteur.MainPerso;

public class GenererAmulette {

    public static void genererAmulette(ListeElements totalElements,Element perso){
        ListeElements elements = new ListeElements();
        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }
        elements2.ajouterElement(perso);
        boolean possible = false;
        while (!possible) {
            int x1=0,y1=0,x2=0,y2=0;
            possible = true;
            x1 = (int) (Math.random() * (MainPerso.WIDTH-Personnage.TAILLE_PERSO));
            y1 = (int) (Math.random() * (MainPerso.HEIGHT-Personnage.TAILLE_PERSO));
            x2 = x1 + Amulette.TAILLE_AMULETTE;
            y2 = y1 + Amulette.TAILLE_AMULETTE;
        }
    }
}

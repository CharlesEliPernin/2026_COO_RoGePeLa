package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.Amulette;
import Moteur.ZeldiabloJeu.Modele.Couple;
import Moteur.ZeldiabloJeu.Modele.Element;
import Moteur.ZeldiabloJeu.Modele.ListeElements;

public class GenererAmulette {

    public static Amulette genererAmulette(ListeElements totalElements, Element perso){
        ListeElements elements = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements.ajouterElement(elt);
        }
        elements.ajouterElement(perso);
        Amulette amulette=null;

        boolean possible = false;

        while (!possible) {
            int x1=0,y1=0,x2=0,y2=0;
            possible = true;
            x1 = (int) (Math.random() * (MainPerso.WIDTH- Amulette.TAILLE_AMULETTE));
            y1 = (int) (Math.random() * (MainPerso.HEIGHT- Amulette.TAILLE_AMULETTE));
            x2 = x1 + Amulette.TAILLE_AMULETTE;
            y2 = y1 + Amulette.TAILLE_AMULETTE;

            for (Element elt : elements.getElements()) {
                if (elt.estDedans(x1, y1, Amulette.TAILLE_AMULETTE) || elt.estDedans(x2, y2,Amulette.TAILLE_AMULETTE)
                        || (x1>=40 && x1<= MainPerso.WIDTH-40 && y1>=40 && y1<= MainPerso.HEIGHT-40)) {
                    possible = false;
                    break;
                }
            }
            if (possible) {
                amulette = new Amulette(new Couple(x1,y1),new Couple(x2,y2),"amulette");
                amulette.setTraversable(true);
                elements.ajouterElement(amulette);
            }
        }
        return amulette;
    }


}

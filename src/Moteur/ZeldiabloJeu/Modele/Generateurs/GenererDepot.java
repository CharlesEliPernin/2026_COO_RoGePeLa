package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.*;

public class GenererDepot {

    public static Depot genererDepot(ListeElements totalElements, Element perso){
        ListeElements elements = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements.ajouterElement(elt);
        }
        elements.ajouterElement(perso);
        Depot depot=null;

        boolean possible = false;

        while (!possible) {
            int x1=0,y1=0,x2=0,y2=0;
            possible = true;
            x1 = (int) (Math.random() * (MainPerso.WIDTH-80- Amulette.TAILLE_AMULETTE));
            y1 = (int) (Math.random() * (MainPerso.HEIGHT-80- Amulette.TAILLE_AMULETTE));
            x2 = x1 + Amulette.TAILLE_AMULETTE;
            y2 = y1 + Amulette.TAILLE_AMULETTE;

            for (Element elt : elements.getElements()) {
                if (elt.estDedans(x1, y1, Amulette.TAILLE_AMULETTE) || elt.estDedans(x2, y2,Amulette.TAILLE_AMULETTE) ) {
                    possible = false;
                    break;
                }
            }
            if (possible) {
                depot = new Depot(new Couple(x1,y1),new Couple(x2,y2),"amulette");
                depot.setTraversable(true);
                elements.ajouterElement(depot);
            }
        }
        return depot;
    }


}

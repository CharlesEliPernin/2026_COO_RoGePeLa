package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.Couple;
import Moteur.ZeldiabloJeu.Modele.ListeElements;
import Moteur.ZeldiabloJeu.Modele.Mur;
import Moteur.ZeldiabloJeu.Modele.Personnage;

public class GenererMurs {
    public static ListeElements genererLimite() {
        ListeElements elements = new ListeElements();
        Mur lHaut = new Mur(new Couple(0, 0), new Couple(MainPerso.WIDTH, 20));
        Mur lDroit = new Mur(new Couple(MainPerso.WIDTH - 20, 0), new Couple(MainPerso.WIDTH, MainPerso.HEIGHT));
        Mur lGauche = new Mur(new Couple(0, 0), new Couple(20, MainPerso.HEIGHT));
        Mur lBas = new Mur(new Couple(0, MainPerso.HEIGHT - 20), new Couple(MainPerso.WIDTH, MainPerso.HEIGHT));

        elements.ajouterElement(lHaut);
        elements.ajouterElement(lDroit);
        elements.ajouterElement(lGauche);
        elements.ajouterElement(lBas);
        return elements;

    }

    public static ListeElements genererMurs(int nbMurs, ListeElements elements, Personnage j) {
        ListeElements murs = new ListeElements();
        return murs;
    }
}

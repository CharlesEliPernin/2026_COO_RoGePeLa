package Moteur.Personnage;

import Moteur.MainPerso;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class GenererMurs {

    public static ListeElements genererLimite(){
        ListeElements elements = new ListeElements();
        Mur lHaut = new Mur(new Couple(0,0),new Couple(MainPerso.width,20));
        Mur lDroit = new Mur(new Couple(MainPerso.width-20,0),new Couple(MainPerso.width,MainPerso.height));
        Mur lGauche = new Mur(new Couple(0,0),new Couple(20,MainPerso.height));
        Mur lBas = new Mur(new Couple(0,MainPerso.height-20),new Couple(MainPerso.width,MainPerso.height));

        elements.ajouterElement(lHaut);
        elements.ajouterElement(lDroit);
        elements.ajouterElement(lGauche);
        elements.ajouterElement(lBas);
        return elements;



    }
}

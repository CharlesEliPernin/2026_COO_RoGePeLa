package Moteur.Personnage;

import Moteur.MainPerso;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class GenererMurs {

    public static ArrayList<Element> genererLimite(){
        ArrayList<Element> elements = new ArrayList<>();
        Mur lHaut = new Mur(new Couple(0,0),new Couple(MainPerso.width,10));
        Mur lDroit = new Mur(new Couple(MainPerso.width-10,0),new Couple(MainPerso.width,MainPerso.height));
        Mur lGauche = new Mur(new Couple(0,0),new Couple(10,MainPerso.height));
        Mur lBas = new Mur(new Couple(0,MainPerso.height-10),new Couple(MainPerso.width,MainPerso.height));

        elements.add(lHaut);
        elements.add(lDroit);
        elements.add(lGauche);
        elements.add(lBas);
        return elements;



    }
}

package Moteur.ZeldiabloJeu.Modele;

import Moteur.MainPerso;

/**
 * Classe Mur, permet de definir l'objet mur
 */
public class Mur extends Element{

    /**
     * constructeur mur
     * @param couple1
     * @param couple2
     */
    public Mur(Couple couple1, Couple couple2){
        super(couple1, couple2);
    }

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
}
package Moteur.Personnage;

import java.util.ArrayList;

/**
 * liste des elements du jeu
 */
public class ListeElements {
    /**
     * liste d'elements divers (murs, monstres, etc)
     */
    private ArrayList<Element> elements;
    public ListeElements(){
        this.elements = new ArrayList<Element>();
    }

    /**
     * ajoute un element a la liste
     */
    public void ajouterElement(Element e) {
        elements.add(e);
    }

    /**
     * getter de la liste d'elements
     * @return la liste d'elements
     */
    public ArrayList<Element> getElements() {
        return elements;
    }


}

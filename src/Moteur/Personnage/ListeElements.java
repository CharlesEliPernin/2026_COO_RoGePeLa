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

    public static ListeElements concat(ListeElements l1, ListeElements l2){
        for (Element elt : l1.getElements()){
            l2.ajouterElement(elt);
        }
        return l2;
    }

    /**
     * getter de la liste d'elements
     * @return la liste d'elements
     */
    public ArrayList<Element> getElements() {
        return elements;
    }


}

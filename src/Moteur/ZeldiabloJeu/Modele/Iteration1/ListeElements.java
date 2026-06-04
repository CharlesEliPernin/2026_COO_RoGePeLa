package Moteur.ZeldiabloJeu.Modele.Iteration1;

import java.util.ArrayList;

/**
 * liste d'elements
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
     * concatene 2 listes d'elements
     * @param l1 1ere liste
     * @param l2 2eme liste
     * @return la liste concatene
     */
    public static ListeElements concat(ListeElements l1, ListeElements l2){
        ListeElements l = new ListeElements();
        for (Element elt : l1.getElements()){
            l.ajouterElement(elt);
        }
        for (Element elt : l2.getElements()){
            l.ajouterElement(elt);
        }
        return l;
    }

    /**
     * getter de la liste d'elements
     * @return la liste d'elements
     */
    public ArrayList<Element> getElements() {
        return elements;
    }


}

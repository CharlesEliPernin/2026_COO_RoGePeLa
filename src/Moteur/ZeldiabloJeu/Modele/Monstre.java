package Moteur.ZeldiabloJeu.Modele;

import Moteur.MainPerso;
import Moteur.moteurJeu.Commande;

/**
 * monstre
 */
public class Monstre extends Vivant{
    public static final int TAILLE_MONSTRE = 40;
    /**
     * constructeur
     * @param c1 1er couple de coordonnees
     * @param c2 2eme couple de coordonnees
     */
    public Monstre(Couple c1, Couple c2){
        super(c1,c2,5,1);
    }


    /**
     * methode qui permet de generer un monstre
     * @param nbMonstre nombre de monstre a generer
     * @param totalElements liste des elements du jeu
     * @param perso personnage du jeu
     * @return liste des elements du jeu avec les monstres
     */
    public static ListeElements genererMonstre(int nbMonstre,ListeElements totalElements,Element perso){
        ListeElements elements = new ListeElements();

        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }
        elements2.ajouterElement(perso);
        boolean possible = false;
        for (int i = 0; i < nbMonstre; i++) {
            possible = false;
            int x1=0,y1=0,x2=0,y2=0;
            while (! possible) {
                possible = true;
                x1 = (int) (Math.random() * (MainPerso.WIDTH-TAILLE_MONSTRE));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT-TAILLE_MONSTRE));
                x2 = x1 + TAILLE_MONSTRE;
                y2 = y1 + TAILLE_MONSTRE;

                for (Element elt : elements2.getElements()) {
                    if (elt.estDedans(x1, y1, TAILLE_MONSTRE) || elt.estDedans(x2, y2,TAILLE_MONSTRE) ) {
                        possible = false;
                        break;
                    }
                }
            }

            Monstre m = new Monstre(new Couple(x1,y1),new Couple(x2,y2));
            elements.ajouterElement(m);
            elements2.ajouterElement(m);


        }


        return elements;
    } 

    public void deplacer(Commande c, ListeElements elements){}


}

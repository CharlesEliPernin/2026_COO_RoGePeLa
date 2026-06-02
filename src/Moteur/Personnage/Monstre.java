package Moteur.Personnage;

import Moteur.MainPerso;

/**
 * monstre
 */
public class Monstre extends Element{

    public static int[] TAILLE_MONSTRE = {40,40} ;
    /**
     * attributs du monstre:
     * degats, vie, vitesse
     */
    private int degats;
    private int vie;
    private int vitesse;

    /**
     * constructeur
     * @param c1 1er couple de coordonnees
     * @param c2 2eme couple de coordonnees
     */
    public Monstre(Couple c1, Couple c2){
        super(c1,c2);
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
                x1 = (int) (Math.random() * (MainPerso.WIDTH-Monstre.TAILLE_MONSTRE[0]));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT-Monstre.TAILLE_MONSTRE[1]));
                x2 = x1 + Monstre.TAILLE_MONSTRE[0];
                y2 = y1 + Monstre.TAILLE_MONSTRE[1];

                for (Element elt : elements2.getElements()) {
                    if (elt.estDedans(x1, y1, Monstre.TAILLE_MONSTRE[0], Monstre.TAILLE_MONSTRE[1]) || elt.estDedans(x2, y2, Monstre.TAILLE_MONSTRE[0], Monstre.TAILLE_MONSTRE[1]) ) {
                        possible = false;
                        break;
                    }
                }
            }

            Monstre m = new Monstre(new Couple(x1,y1),new Couple(x2,y2));
            elements.ajouterElement(m);
            elements2.ajouterElement(m);
            System.out.println(x1 + " " + y1 + " " + x2 + " " + y2);

        }


        return elements;
    }



    /**
     *  getter vie
     * @return vie du monstre
     */
    public int getVie() {
        return vie;
    }

    /**
     * getter degats
     * @return degats du monstre
     */
    public int getDegats() {
        return degats;
    }

    /**
     * getter vitesse
     * @return vitesse du monstre
     */
    public int getVitesse() {
        return vitesse;
    }

}

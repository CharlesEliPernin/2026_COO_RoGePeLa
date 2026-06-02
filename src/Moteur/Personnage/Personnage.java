package Moteur.Personnage;

import Moteur.moteurJeu.Commande;

/**
 * Classe personnage qui gère les coordonnées et déplacements du personnage
 */
public class Personnage extends Element{
    public static final Couple INITIAL = new Couple(500,360);
    private Couple positionPerso = new Couple(INITIAL.getX(),INITIAL.getY());
    public static final int TAILLE = 20;
    public static int[] TAILLE_PERSO = {TAILLE,TAILLE} ;


    private int vie;
    /**
     * Constructeur qui initialise les coordonnées du personnage par défaut à (500,360)
     */
    public Personnage(){
        super(Personnage.INITIAL,new Couple(500+TAILLE_PERSO[0],360+TAILLE_PERSO[1]));
        this.vie = 5;
    }

    /**
     * Déplace le personnage en fonction de la commande donnée. Le mouvement est
     * conditionné par la possibilité de déplacement vérifiée via la liste des éléments.
     *
     * @param c L'objet Commande contenant les instructions de direction (haut, bas, gauche, droite).
     * @param elements La liste des éléments présents dans l'environnement du jeu utilisée pour vérifier
     *                 si le déplacement est possible.
     */
    public void deplacer(Commande c, ListeElements elements){
        //On prévoit de modifier les coordonnées en fonction de la commande
        if(c.droite){
            this.positionPerso.setX(this.positionPerso.getX()+Deplacement.deplacementPossible(this.positionPerso.getX(),this.positionPerso.getY(),elements,"droite",TAILLE,TAILLE));
        } else if(c.gauche){
            this.positionPerso.setX(this.positionPerso.getX()-Deplacement.deplacementPossible(this.positionPerso.getX(),this.positionPerso.getY(),elements,"gauche",TAILLE,TAILLE));
        } else if (c.haut){
            this.positionPerso.setY(this.positionPerso.getY()-Deplacement.deplacementPossible(this.positionPerso.getX(),this.positionPerso.getY(),elements,"haut",TAILLE,TAILLE));
        } else if (c.bas){
            this.positionPerso.setY(this.positionPerso.getY()+Deplacement.deplacementPossible(this.positionPerso.getX(),this.positionPerso.getY(),elements,"bas",TAILLE,TAILLE));

        }
    }

    /**
     * Guetteur
     *
     * @return x
     */
    public int getX() {
        return this.positionPerso.getX();
    }

    /**
     * Guetteur
     * @return y
     */
    public int getY() {
        return this.positionPerso.getY();
    }

    public void subirDegat(){
        this.vie -= 1;
        if(this.vie < 0){
            this.vie = 0;
        }
    }
}

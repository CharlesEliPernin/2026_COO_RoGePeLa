package Moteur.ZeldiabloJeu.Modele.Iteration1;

import Moteur.ZeldiabloJeu.Modele.Iteration2.Vivant;
import Moteur.moteurJeu.Commande;

/**
 * Classe personnage qui gère les coordonnées et déplacements du personnage
 */
public class Personnage extends Vivant {
    public static final Couple INITIAL = new Couple(500,360);
    private Couple positionPerso = new Couple(INITIAL.getX(),INITIAL.getY());
    public static final int TAILLE_PERSO = 20;
    private boolean possedeAmulette;


    /**
     * Constructeur qui initialise les coordonnées du personnage par défaut à (500,360)
     */
    public Personnage(){
        super(Personnage.INITIAL,new Couple(500+TAILLE_PERSO,360+TAILLE_PERSO),5,3);
        this.possedeAmulette = false;
    }


    /**
     * Déplace le personnage en fonction de la commande donnée. Le mouvement est
     * conditionné par la possibilité de déplacement vérifiée via la liste des éléments.
     *
     * @param c L'objet Commande contenant les instructions de direction (haut, bas, gauche, droite).
     * @param elements La liste des éléments présents dans l'environnement du jeu utilisée pour vérifier
     *                 si le déplacement est possible.
     */
    public void deplacer(Commande c, ListeElements elements) {
        if (c.droite) {
            int d = Deplacement.deplacementPossible(this, elements, "droite", TAILLE_PERSO);
            this.positionPerso.setX(this.positionPerso.getX() + d);
            this.getCouples()[1].setX(this.getCouples()[1].getX() + d);
        }
        if (c.gauche) {
            int d = Deplacement.deplacementPossible(this, elements, "gauche", TAILLE_PERSO);
            this.positionPerso.setX(this.positionPerso.getX() - d);
            this.getCouples()[1].setX(this.getCouples()[1].getX() - d);
        }
        if (c.haut) {
            int d = Deplacement.deplacementPossible(this, elements, "haut", TAILLE_PERSO);
            this.positionPerso.setY(this.positionPerso.getY() - d);
            this.getCouples()[1].setY(this.getCouples()[1].getY() - d);
        }
        if (c.bas) {
            int d = Deplacement.deplacementPossible(this, elements, "bas", TAILLE_PERSO);
            this.positionPerso.setY(this.positionPerso.getY() + d);
            this.getCouples()[1].setY(this.getCouples()[1].getY() + d);
        }
    }

    /**
     *
     * @return x du premier couple
     */
    public int getX1(){
        return this.positionPerso.getX();
    }

    /**
     *
     * @return y du premier couple
     */
    public int getY1(){
        return this.positionPerso.getY();
    }


    /**
     *
     * @return x du deuxieme couple
     */
    public int getX2(){
        return this.getCouples()[1].getX();
    }

    /**
     *
     * @return y du deuxieme couple
     */
    public int getY2(){
        return this.getCouples()[1].getY();
    }

    /**
     *
     * @return vrai si possede amulette, faux sinon
     */
    public boolean getAmulette(){
        return this.possedeAmulette;
    }

    /**
     *
     * @param amulette vrai si possede amulette, faux sinon
     */
    public void setAmulette(boolean amulette){
        this.possedeAmulette = amulette;
    }





}

package Moteur.ZeldiabloJeu.Modele.Iteration1;

import Moteur.ZeldiabloJeu.Modele.Iteration2.Vivant;
import Moteur.moteurJeu.Commande;

/**
 * monstre
 */
public class Monstre extends Vivant {
    public static final int TAILLE_MONSTRE = 20;
    private Couple positionMonstre;
    /**
     * constructeur
     * @param c1 1er couple de coordonnees
     * @param c2 2eme couple de coordonnees
     */
    public Monstre(Couple c1, Couple c2){
        super(c1,c2,5,1);
        this.positionMonstre = c1;
    }




    public void deplacer(Commande c, ListeElements elements){

    }

    /**
     * deplace le monstre selon la direction
     * @param dir direction du monstre
     * @param elements liste de tous les elements du jeu
     */
    public void deplacer(String dir, ListeElements elements) {
        if (dir.equals("droite")) {
            int d = Deplacement.deplacementPossible(this, elements, "droite", TAILLE_MONSTRE);
            this.getCouples()[0].setX(this.getCouples()[0].getX() + d);
            this.getCouples()[1].setX(this.getCouples()[1].getX() + d);
        }
        if (dir.equals("gauche")) {
            int d = Deplacement.deplacementPossible(this, elements, "gauche", TAILLE_MONSTRE);
            this.getCouples()[0].setX(this.getCouples()[0].getX() - d);
            this.getCouples()[1].setX(this.getCouples()[1].getX() - d);
        }
        if (dir.equals("haut")) {
            int d = Deplacement.deplacementPossible(this, elements, "haut", TAILLE_MONSTRE);
            this.getCouples()[0].setY(this.getCouples()[0].getY() - d);
            this.getCouples()[1].setY(this.getCouples()[1].getY() - d);
        }
        if (dir.equals("bas")) {
            int d = Deplacement.deplacementPossible(this, elements, "bas", TAILLE_MONSTRE);
            this.getCouples()[0].setY(this.getCouples()[0].getY() + d);
            this.getCouples()[1].setY(this.getCouples()[1].getY() + d);
        }
    }

    @Override
    public int getX1() {
        return this.getCouples()[0].getX();
    }
    @Override
    public int getY1() {
        return this.getCouples()[0].getY();
    }

    public int getX2(){
        return this.getCouples()[1].getX();
    }
    public int getY2(){
        return this.getCouples()[1].getY();
    }

    public void setY(int y){
        this.getCouples()[0].setY(y);
    }
    public void setX(int x){
        this.getCouples()[0].setX(x);
    }
}

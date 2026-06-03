package Moteur.ZeldiabloJeu.Modele;

import Moteur.moteurJeu.Commande;

/**
 * monstre
 */
public class Monstre extends Vivant{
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

    public void deplacer(String dir,ListeElements elements){
        //On prévoit de modifier les coordonnées en fonction de la commande
        if(dir.equals("droite")){
            this.positionMonstre.setX(this.positionMonstre.getX()+Deplacement.deplacementPossible(this,elements,"droite",TAILLE_MONSTRE));
        } if(dir.equals("gauche")){
            this.positionMonstre.setX(this.positionMonstre.getX()-Deplacement.deplacementPossible(this,elements,"gauche",TAILLE_MONSTRE));
        } if (dir.equals("haut")){
            this.positionMonstre.setY(this.positionMonstre.getY()-Deplacement.deplacementPossible(this,elements,"haut",TAILLE_MONSTRE));
        } if (dir.equals("bas")){
            this.positionMonstre.setY(this.positionMonstre.getY()+Deplacement.deplacementPossible(this,elements,"bas",TAILLE_MONSTRE));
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

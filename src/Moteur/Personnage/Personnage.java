package Moteur.Personnage;

import Moteur.moteurJeu.Commande;

public class Personnage {
    private int x;
    private int y;

    public Personnage(){
        this.x = 500;
        this.y = 360;
    }

    public void deplacer(Commande c, ListeElements elements){
        int xSuivant = x;
        int ySuivant = y;

        if(c.droite){
            x += Deplacement.deplacementPossible(x,y,elements,"droite",DessinPerso.TAILLE);
        } else if(c.gauche){
            x += Deplacement.deplacementPossible(x,y,elements,"gauche",DessinPerso.TAILLE);
        } else if (c.haut){
            y += Deplacement.deplacementPossible(x,y,elements,"haut",DessinPerso.TAILLE);
        } else if (c.bas){
            y += Deplacement.deplacementPossible(x,y,elements,"bas",DessinPerso.TAILLE);
        }




    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

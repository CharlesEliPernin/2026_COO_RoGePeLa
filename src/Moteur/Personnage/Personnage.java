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
            xSuivant+=20;
        } else if(c.gauche){
            xSuivant-=20;
        } else if (c.haut){
            ySuivant-=20;
        } else if (c.bas){
            ySuivant+=20;
        }

        if (Deplacement.deplacementPossible(xSuivant, ySuivant, elements)){
            x = xSuivant;
            y = ySuivant;
        }


    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

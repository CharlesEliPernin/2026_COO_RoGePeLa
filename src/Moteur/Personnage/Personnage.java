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
            xSuivant+=DessinPerso.TAILLE/2;
        } else if(c.gauche){
            xSuivant-=DessinPerso.TAILLE/2;
        } else if (c.haut){
            ySuivant-=DessinPerso.TAILLE/2;
        } else if (c.bas){
            ySuivant+=DessinPerso.TAILLE/2;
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

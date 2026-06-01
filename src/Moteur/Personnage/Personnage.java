package Moteur.Personnage;

import Moteur.moteurJeu.Commande;

public class Personnage {
    private int x;
    private int y;

    public Personnage(){
        this.x = 200;
        this.y = 200;
    }
    public void deplacer(Commande c){
        if(c.droite && this.x+10 < 380){
            x+=10;
        } else if(c.gauche && this.x-10>0){
            x-=10;
        } else if (c.haut && this.y-10 > 0){
            y-=10;
        } else if (c.bas && this.y+10 < 380){
            y+=10;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

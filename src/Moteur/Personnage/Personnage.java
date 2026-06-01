package Moteur.Personnage;

import Moteur.moteurJeu.Commande;

public class Personnage {
    private int x;
    private int y;

    public Personnage(){
        this.x = 500;
        this.y = 350;
    }
    public void deplacer(Commande c){
        if(c.droite && this.x+20 < 980){
            x+=20;
        } else if(c.gauche && this.x-20>0){
            x-=20;
        } else if (c.haut && this.y-20 > 0){
            y-=20;
        } else if (c.bas && this.y+20 < 680){
            y+=20;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

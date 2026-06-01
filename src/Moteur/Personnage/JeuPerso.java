package Moteur.Personnage;

import Moteur.moteurJeu.Commande;
import Moteur.moteurJeu.Jeu;

public class JeuPerso implements Jeu {
    private Personnage perso;

    public JeuPerso(){
        this.perso = new Personnage();
    }

    public void evoluer(Commande c){
        perso.deplacer(c);
    }

    public boolean etreFini(){
        return false;
    }

    public Personnage getPerso(){
        return this.perso;
    }
}

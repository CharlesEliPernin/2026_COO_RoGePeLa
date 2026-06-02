package Moteur.Personnage;

import Moteur.moteurJeu.Commande;
import Moteur.moteurJeu.Jeu;

public class JeuPerso implements Jeu {


    private Personnage perso;
    private ListeElements murs;
    private ListeElements monstres;

    public JeuPerso(){
        this.murs = GenererMurs.genererLimite();
        this.perso = new Personnage();
        this.monstres = GenererMonstre.genererMonstre2(3,murs,perso);
    }

    public void evoluer(Commande c){
        perso.deplacer(c, murs);
    }

    public boolean etreFini(){
        return false;
    }

    public Personnage getPerso(){
        return this.perso;
    }

    public ListeElements getMurs() { return this.murs;}

    public ListeElements getMonstres() {
        return monstres;
    }
}

package Moteur.Personnage;

import Moteur.moteurJeu.Commande;
import Moteur.moteurJeu.Jeu;

public class JeuPerso implements Jeu {


    private Personnage perso;
    private ListeElements murs;
    private ListeElements monstres;
    private ListeElements all;

    public JeuPerso(){
        this.perso = new Personnage();
        this.murs = GenererMurs.genererLimite();
        this.monstres = GenererMonstre.genererMonstre2(40,murs,perso);
        this.all = ListeElements.concat(monstres,murs);
    }

    public void evoluer(Commande c){
        perso.deplacer(c, all);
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

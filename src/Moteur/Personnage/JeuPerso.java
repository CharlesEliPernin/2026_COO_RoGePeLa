package Moteur.Personnage;

import Moteur.moteurJeu.Commande;
import Moteur.moteurJeu.Jeu;

public class JeuPerso implements Jeu {
    private Personnage perso;
    private ListeElements murs = GenererMurs.genererLimite();

    private ListeElements monstres = GenererMonstre.genererMonstre(3, murs);
    public JeuPerso(){
        this.perso = new Personnage();
    }

    public void evoluer(Commande c){
        perso.deplacer(c, ListeElements.concat(monstres, murs));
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

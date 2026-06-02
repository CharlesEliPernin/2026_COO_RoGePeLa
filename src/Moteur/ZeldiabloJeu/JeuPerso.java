package Moteur.ZeldiabloJeu;

import Moteur.ZeldiabloJeu.Modele.*;
import Moteur.moteurJeu.Commande;
import Moteur.moteurJeu.Jeu;

public class JeuPerso implements Jeu {


    private Personnage perso;
    private ListeElements murs;
    private ListeElements monstres;
    private ListeElements casesPieges;
    private ListeElements all;

    public JeuPerso(){
        this.perso = new Personnage();
        this.murs = Mur.genererLimite();
        this.monstres = Monstre.genererMonstre(40,murs,perso);
        this.all = ListeElements.concat(monstres,murs);
        this.casesPieges = GenererCasePiege.genererCasePiege(20,this.all,perso);
        this.all = ListeElements.concat(all,casesPieges);
    }

    public void evoluer(Commande c){
        perso.deplacer(c, all);
    }

    public boolean etreFini(){
        return !perso.estVivant();
    }

    public Personnage getPerso(){
        return this.perso;
    }

    public ListeElements getMurs() { return this.murs;}

    public ListeElements getMonstres() {
        return monstres;
    }

    public ListeElements getCasesPieges() {
        return casesPieges;
    }



}

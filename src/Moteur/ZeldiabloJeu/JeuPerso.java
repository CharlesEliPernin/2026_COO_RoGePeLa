package Moteur.ZeldiabloJeu;

import Moteur.ZeldiabloJeu.Modele.*;
import Moteur.ZeldiabloJeu.Modele.Generateurs.*;
import Moteur.moteurJeu.Commande;
import Moteur.moteurJeu.Jeu;

import java.util.ArrayList;

public class JeuPerso implements Jeu {


    private Personnage perso;
    private ListeElements murs;
    private ListeElements monstres;
    private ListeElements casesPieges;
    private ListeElements all;
    private Amulette amulette;
    private Depot depot;

    public JeuPerso(){
        this.all = new ListeElements();
        this.perso = new Personnage();
        this.murs = GenererMurs.genererLimite();
        this.murs = ListeElements.concat(murs,GenererMurs.genererMurs(70,murs,this.perso));
        this.all = ListeElements.concat(all,murs);
        this.amulette = GenererAmulette.genererAmulette(all, this.perso);
        this.all.ajouterElement(amulette);
        this.depot = GenererDepot.genererDepot(all, this.perso);
        this.all.ajouterElement(depot);
        this.monstres = GenererMonstre.genererMonstre(10,all, this.perso);
        this.all = ListeElements.concat(monstres,all);
        this.casesPieges = GenererCasePiege.genererCasePiege(20,all, this.perso);
        this.all = ListeElements.concat(all,casesPieges);
    }

    public void evoluer(Commande c){
        perso.deplacer(c, all);


    }

    public void evoluerMonstre(){
//        for(Element m :  this.monstres.getElements()){
//            Monstre monstre = (Monstre)m;
//            ArrayList<Couple> liste =  CalculChemin.calculerChemin(this.perso,monstre,this.all);
//            ((Monstre) m).deplacer(Deplacement.allerVers(liste.getFirst(),monstre),all);
//        }
    }

    public boolean etreFini(){
        return !perso.estVivant() || depot.estDepose();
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

    public Element getAmulette() {
        return amulette;
    }

    public Element getDepot() {return depot;}



}

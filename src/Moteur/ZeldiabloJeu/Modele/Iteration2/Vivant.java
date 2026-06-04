package Moteur.ZeldiabloJeu.Modele.Iteration2;

import Moteur.ZeldiabloJeu.Modele.Iteration1.Couple;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Element;
import Moteur.ZeldiabloJeu.Modele.Iteration1.ListeElements;
import Moteur.moteurJeu.Commande;

import java.util.ArrayList;

/**
 * classe Vivant enfant de Element represente un personnage ou un monstre
 */
public abstract class Vivant extends Element {
    /**
     * vie, degats
     * sang permet de placer le graphique du sang lors d'une collision
     */
    private int vie, degats;
    private ArrayList<Couple> sang;


    /**
     * Constructeur
     * @param couple1
     * @param couple2
     * @param vie
     * @param degats
     */
    public Vivant(Couple couple1, Couple couple2, int vie, int degats){
        super(couple1,couple2);
        this.vie = vie;
        this.degats = degats;
        this.sang = new ArrayList<>();
    }

    public abstract void deplacer(Commande c, ListeElements elements);

    /**
     * Subir degat qui soustrait le param à la vie du vivant
     * @param d
     */
    public void subirDegat(int d){
        this.vie -= d;
        if(this.vie <= 0){
            this.vie = 0;
            // generation du sang
            for (int i = this.getCouples()[0].getX(); i<this.getCouples()[1].getX(); i++){
                for (int j = this.getCouples()[0].getY(); j<this.getCouples()[1].getY(); j++){
                    double hasard = Math.random();
                    if (hasard <= 0.33){
                        sang.add(new Couple(i, j));
                    }
                }
            }
        }
    }

    /**
     * guetteur pour le sang
     * @return
     */
    public ArrayList<Couple> getSang() {
        return sang;
    }


    /**
     *  getter vie
     * @return vie du monstre
     */
    public int getVie() {
        return vie;
    }

    /**
     * getter degats
     * @return degats du monstre
     */
    public int getDegats(){
        return this.degats;
    }


    /**
     * setter vie
     * @param vie
     */
    public void setVie(int vie) {
        this.vie = vie;
    }

    /**
     * setter degats
     * @param degats
     */
    public void setDegats(int degats) {
        this.degats = degats;
    }

    public boolean estVivant(){
        return this.vie > 0;
    }




    public abstract int getX1();
    public abstract int getY1();
    public abstract int getX2();
    public abstract int getY2();
}

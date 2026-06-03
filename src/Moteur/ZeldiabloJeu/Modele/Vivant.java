package Moteur.ZeldiabloJeu.Modele;

import Moteur.moteurJeu.Commande;

public abstract class Vivant extends Element{
    private int vie, degats;


    public Vivant(Couple couple1, Couple couple2, int vie, int degats){
        super(couple1,couple2);
        this.vie = vie;
        this.degats = degats;
    }

    public abstract void deplacer(Commande c, ListeElements elements);

    public void subirDegat(int i){
        this.vie -= i;
        if(this.vie < 0){
            this.vie = 0;
        }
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
    public int getDegats() {
        return degats;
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

    public int getDegats(int i){
        return this.degats;
    }


    public abstract int getX();
    public abstract int getY();
}

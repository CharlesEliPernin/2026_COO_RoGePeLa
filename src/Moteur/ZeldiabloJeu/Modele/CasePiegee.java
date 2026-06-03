package Moteur.ZeldiabloJeu.Modele;

import java.util.ArrayList;

public class CasePiegee extends Element{

    private Boolean active;
    private ArrayList<Couple> sang;
    /**
     * Constructeur de la classe élement qui prend en param deux couples qui représente les coo des extrémités de l'élément
     *
     * @param couple1
     * @param couple2
     */
    public CasePiegee(Couple couple1, Couple couple2) {
        super(couple1, couple2);
        this.active = true;
        this.setTraversable(true);
        this.sang = new ArrayList<Couple>();
    }

    public void activer(){
        this.active = false;
        for (int i = this.getCouples()[0].getX(); i<this.getCouples()[1].getX(); i++){
            for (int j = this.getCouples()[0].getY(); j<this.getCouples()[1].getY(); j++){
                double hasard = Math.random();
                if (hasard <= 0.10){
                    sang.add(new Couple(i, j));
                }
            }
        }
    }

    public boolean getActive(){
        return this.active;
    }

    public ArrayList<Couple> getSang(){
        return this.sang;
    }




}

package Moteur.ZeldiabloJeu.Modele.Iteration2;

import Moteur.ZeldiabloJeu.Modele.Iteration1.Couple;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Element;

import java.util.ArrayList;

public class CasePiegee extends Element {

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

    /**
     * active la case piegee, dis aussi ou placer le sang lors de la collision
     */
    public void activer(){
        this.active = false;
        // generation du sang
        for (int i = this.getCouples()[0].getX(); i<this.getCouples()[1].getX(); i++){
            for (int j = this.getCouples()[0].getY(); j<this.getCouples()[1].getY(); j++){
                double hasard = Math.random();
                if (hasard <= 0.10){
                    sang.add(new Couple(i, j));
                }
            }
        }
    }

    /**
     *
     * @return vrai si la case piegee est active faux sinon
     */
    public boolean getActive(){
        return this.active;
    }

    /**
     *
     * @return liste des couples qui contient les coordonnees du sang
     */
    public ArrayList<Couple> getSang(){
        return this.sang;
    }




}

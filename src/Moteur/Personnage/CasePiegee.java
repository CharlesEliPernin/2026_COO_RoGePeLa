package Moteur.Personnage;

public class CasePiegee extends Element{

    private Boolean active;
    /**
     * Constructeur de la classe élement qui prend en param deux couples qui représente les coo des extrémités de l'élément
     *
     * @param couple1
     * @param couple2
     */
    public CasePiegee(Couple couple1, Couple couple2) {
        this.active = true;
        super(couple1, couple2);
    }

    public void activer(){
        this.active = false;
    }

    public boolean getActive(){
        return this.active;
    }


}

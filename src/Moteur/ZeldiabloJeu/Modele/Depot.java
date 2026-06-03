package Moteur.ZeldiabloJeu.Modele;

public class Depot extends Objet{
    public static final int TAILLE_AMULETTE = 20;
    private boolean depose;
    public Depot(Couple c1, Couple c2,String tag){
        super(c1,c2,tag);
        this.depose = false;
    }

    public void depose(Personnage j){
        if (j.getAmulette()){
            this.depose = true;
        }
    }

    public boolean estDepose(){
        return this.depose;
    }

}

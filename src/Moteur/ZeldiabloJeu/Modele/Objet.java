package Moteur.ZeldiabloJeu.Modele;

public abstract class Objet extends Element {

    private String tag;
    public Objet(Couple c1, Couple c2,String tag) {
        super(c1,c2);
        this.tag = tag;
    }


    public String getTag() {
        return tag;
    }
}

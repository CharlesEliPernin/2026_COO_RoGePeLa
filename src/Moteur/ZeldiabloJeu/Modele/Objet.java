package Moteur.ZeldiabloJeu.Modele;

/**
 * classe Objet enfant de Element, represente l'amulette ou tout autre objet du jeu
 */
public abstract class Objet extends Element {
    /**
     * tag, nom de l'objet
     */
    private String tag;
    public Objet(Couple c1, Couple c2,String tag) {
        super(c1,c2);
        this.tag = tag;
    }

    /**
     * getter tag
     * @return renvoie le tag de l'objet
     */
    public String getTag() {
        return tag;
    }
}

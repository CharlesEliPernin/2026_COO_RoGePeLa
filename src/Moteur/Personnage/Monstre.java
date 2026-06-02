package Moteur.Personnage;

/**
 * monstre
 */
public class Monstre extends Element{

    public static int[] TAILLE_MONSTRE = {40,40} ;
    /**
     * attributs du monstre:
     * degats, vie, vitesse
     */
    private int degats;
    private int vie;
    private int vitesse;

    /**
     * constructeur
     * @param c1 1er couple de coordonnees
     * @param c2 2eme couple de coordonnees
     */
    public Monstre(Couple c1, Couple c2){
        super(c1,c2);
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
     * getter vitesse
     * @return vitesse du monstre
     */
    public int getVitesse() {
        return vitesse;
    }

}

package Moteur.Personnage;

/**
 * monstre
 */
public class Monstre extends Element{
    /**
     * attributs du monstre:
     * degats, vie, vitesse, taille
     */
    private int degats;
    private int vie;
    private int vitesse;
    private int taille;

    /**
     * constructeur
     * @param c1 1er couple de coordonnees
     * @param c2 2eme couple de coordonnees
     * @param degats nombre de degats que le monstre peut infliger
     * @param vie nombre de vie que le monstre peut avoir
     * @param vitesse vitesse du monstre
     * @param taille taille du monstre
     */
    public Monstre(Couple c1, Couple c2,int degats, int vie, int vitesse, int taille){
        super(c1,c2);
        this.degats = degats;
        this.vie = vie;
        this.vitesse = vitesse;
        this.taille = taille;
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

    /**
     * getter taille
     * @return taille du monstre
     */
    public int getTaille() {
        return taille;
    }
}

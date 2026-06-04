package Moteur.ZeldiabloJeu.Modele.Iteration1;

/**
 * Sert a representer un couple de coordonnées (x,y)
 */
public class Couple {
    private int x;
    private int y;

    /**
     * Constructeur
     * @param x
     * @param y
     */
    public Couple(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * Guetteur
     * @return x
     */
    public int getX() {
        return x;
    }

    /**
     * Guetteur
     * @return y
     */
    public int getY() {
        return y;
    }

    /**
     * Setteur
     * @param x
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Setteur
     * @param y
     */
    public void setY(int y) {
        this.y = y;
    }


}

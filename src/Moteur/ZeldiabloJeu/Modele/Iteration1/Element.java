package Moteur.ZeldiabloJeu.Modele.Iteration1;

public abstract class Element {
    private Couple c1;
    private Couple c2;
    private boolean estTraversable;

    /**
     * Constructeur de la classe élement qui prend en param deux couples qui représente les coo des extrémités de l'élément
     * @param couple1
     * @param couple2
     */
    public Element(Couple couple1, Couple couple2){
        this.c1 = couple1;
        this.c2 = couple2;
        this.estTraversable = false;
    }

    /**
     * Méthode qui renvoie un booléen selon si les coordonnées passées en paramètre se trouve dans l'élément
     * @param x
     * @param y
     * @return
     */
    public boolean estDedans(int x, int y, int taille){
        return !(this.c2.getX()<x || x+taille<this.c1.getX() ||
                this.c2.getY()<y || y+taille<this.c1.getY());
    }

    /**
     * Guetteur
     *
     * @return le tableau des couples de l'élément
     */
    public Couple[] getCouples(){
        return new Couple[] {c1,c2};
    }

    /**
     * rend traversable en fonction du boolean donné
     * @param b true si traversable, false sinon
     */
    public void setTraversable(boolean b){
        this.estTraversable = b;
    }

    /**
     * renvoie le boolean de traversable
     * @return vrai si traversable, faux sinon
     */
    public boolean estTraversable(){
        return this.estTraversable;
    }


}

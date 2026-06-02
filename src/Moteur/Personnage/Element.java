package Moteur.Personnage;

public abstract class Element {
    private Couple c1;
    private Couple c2;

    /**
     * Constructeur de la classe élement qui prend en param deux couples qui représente les coo des extrémités de l'élément
     * @param couple1
     * @param couple2
     */
    public Element(Couple couple1, Couple couple2){
        this.c1 = couple1;
        this.c2 = couple2;
    }

    /**
     * Méthode qui renvoie un booléen selon si les coordonnées passées en paramètre se trouve dans l'élément
     * @param x
     * @param y
     * @return
     */
    public boolean estDedans(int x, int y){
        // si x1<=x<=x2 et y1<=y<=y2 alors les coordonnées sont dans l'élément
        return ((c1.getX()<=x && x<= c2.getX()-20) && (c1.getY()<=y && y<=c2.getY()-20 ));
    }

    /**
     * Guetteur
     *
     * @return le tableau des couples de l'élément
     */
    public Couple[] getCouples(){
        return new Couple[] {c1,c2};
    }


}

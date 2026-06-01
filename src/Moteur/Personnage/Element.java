package Moteur.Personnage;

public abstract class Element {
    private Couple c1;
    private Couple c2;

    public Element(Couple couple1, Couple couple2){
        this.c1 = couple1;
        this.c2 = couple2;
    }


    public boolean estDedans(int x, int y){
        return ((c1.getX()<=x && x<= c2.getX()-20) && (c1.getY()<=y && y<=c2.getY()-20 ));
    }

    public Couple[] getCouples(){
        return new Couple[] {c1,c2};
    }


}

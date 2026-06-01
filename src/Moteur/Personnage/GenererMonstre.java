package Moteur.Personnage;

import Moteur.MainPerso;

public class GenererMonstre {
    private ListeElements elements;

    public GenererMonstre(ListeElements elements){
        this.elements = elements;
    }

    public void genererMonstre(){
        int x1=0,y1=0,x2=0,y2=0;
        boolean possible = false;
        while(!possible){
            x1 = (int)(Math.random()* MainPerso.WIDTH);
            y1 = (int)(Math.random()*MainPerso.HEIGHT);
            x2 = x1 +10;
            y2 = y1+10;
            possible = Deplacement.deplacementPossible(x1,y1,elements);
            if (possible) possible = Deplacement.deplacementPossible(x2,y2,elements);
        }
        Couple c1= new Couple(x1,y1);
        Couple c2= new Couple(x2,y2);
        Monstre monstre=new Monstre(c1,c2);
        elements.ajouterElement(monstre);
    }
}

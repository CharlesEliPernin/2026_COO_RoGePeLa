package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.*;

public class GenererMurs {
    public static ListeElements genererLimite() {
        ListeElements elements = new ListeElements();
        Mur lHaut = new Mur(new Couple(0, 0), new Couple(MainPerso.WIDTH, 20));
        Mur lDroit = new Mur(new Couple(MainPerso.WIDTH - 20, 0), new Couple(MainPerso.WIDTH, MainPerso.HEIGHT));
        Mur lGauche = new Mur(new Couple(0, 0), new Couple(20, MainPerso.HEIGHT));
        Mur lBas = new Mur(new Couple(0, MainPerso.HEIGHT - 20), new Couple(MainPerso.WIDTH, MainPerso.HEIGHT));

        elements.ajouterElement(lHaut);
        elements.ajouterElement(lDroit);
        elements.ajouterElement(lGauche);
        elements.ajouterElement(lBas);
        return elements;

    }

    public static ListeElements genererMurs(int nbMurs, ListeElements totalElements, Personnage personnage) {
        ListeElements murs = new ListeElements();

        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }

        elements2.ajouterElement(personnage);

        int x1=0,y1=0, x2=0,y2=0;

        boolean possible = false;
        while (murs.getElements().size() < nbMurs) {
            System.out.println(murs.getElements().size());
            possible = false;
            double direction = Math.random();

            while (! possible) {
                possible = true;
                x1 = (int) (Math.random() * (MainPerso.WIDTH));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT));

                if(direction >= 0.5){
                    int distance = (int) ((Math.random() * (MainPerso.WIDTH))/4 +40);
                    x2 = x1 + distance;
                    y2 = y1 + Personnage.TAILLE_PERSO;
                } else {
                    int distance = (int) ((Math.random() * (MainPerso.HEIGHT))/3 +40);
                    x2 = x1 + Personnage.TAILLE_PERSO;
                    y2 = y1 + distance;
                }

                for (int i = x1 - 20; i < x2 + 20; i+=2) {
                    for (int j = y1 - 20; j < y2 + 20; j+=2) {
                        for (Element elt : elements2.getElements()) {
                            if (elt.estDedans(i,j,20)){
                                possible = false;
                                break;
                            }
                        }
                    }
                }
            }

            Mur m = new Mur(new Couple(x1,y1),new Couple(x2,y2));
            murs.ajouterElement(m);
            elements2.ajouterElement(m);

        }



        return murs;
    }
}

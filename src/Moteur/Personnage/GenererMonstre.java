package Moteur.Personnage;

import Moteur.MainPerso;

/**
 * classe qui permet de generer un monstre
 */
public class GenererMonstre {

    /**
     * methode qui permet de generer un monstre
     * @param nbMonstre nombre de monstre a generer
     * @return liste des monstre generer
     */
    public static ListeElements genererMonstre(int nbMonstre, ListeElements totalElements){
        ListeElements elements = new ListeElements();
        //position des 2 couples situant le monstre
        int x1=0,y1=0,x2=0,y2=0;
        Couple c1= new Couple(x1,y1);
        Couple c2= new Couple(x2,y2);
        //verifier si le placement est possible
        boolean possible = false;
        for (int i = 0; i < nbMonstre; i++) {
            while (!possible) {
                //place aléatoirement le monstre
                x1 = (int) (Math.random() * MainPerso.WIDTH-60);
                y1 = (int) (Math.random() * MainPerso.HEIGHT-60);
                //monstre de taille 40
                x2 = x1 + 40;
                y2 = y1 + 40;
                /**
                possible = Deplacement.deplacementPossible(x1, y1, totalElements,);
                if (possible) possible = Deplacement.deplacementPossible(x2, y2, totalElements,40);
            }
            c1.setX(x1);
            c1.setY(y1);
            c2.setX(x2);
            c2.setY(y2);
            Monstre monstre=new Monstre(c1,c2);
            elements.ajouterElement(monstre);
            totalElements.ajouterElement(monstre);
                 **/
            }
        }
        return elements;
    }
}

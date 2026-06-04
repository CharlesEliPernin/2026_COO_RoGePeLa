package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Couple;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Element;
import Moteur.ZeldiabloJeu.Modele.Iteration1.ListeElements;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Personnage;
import Moteur.ZeldiabloJeu.Modele.Iteration2.Mur;

public class GenererMurs {
    /**
     * Génère les limites du laby
     */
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

    /**
     * Génère une ListeElement de murs dans la map, les murs ne se croisent pas et le personnage pourra circuler entre chacun d'eux
     * @param nbMurs le nombre de murs voulu
     * @param totalElements la liste d'élément deja créer
     * @param personnage le personnage
     * @return
     */
    public static ListeElements genererMurs(int nbMurs, ListeElements totalElements, Personnage personnage) {
        // Initialisation des listes copies et copies des elements deja presents
        ListeElements murs = new ListeElements();

        ListeElements elements2 = new ListeElements();

        for (Element elt : totalElements.getElements()) {
            elements2.ajouterElement(elt);
        }

        elements2.ajouterElement(personnage);

        int x1=0,y1=0, x2=0,y2=0;

        boolean possible = false;
        // tant qu'on a pas le nombre de murs voulu
        while (murs.getElements().size() < nbMurs) {

            possible = false;
            // On choisis une direction aléatoire (haut ou bas)
            double direction = Math.random();

            while (! possible) {
                possible = true;
                // position haut gauche du mur aléatoire
                x1 = (int) (Math.random() * (MainPerso.WIDTH));
                y1 = (int) (Math.random() * (MainPerso.HEIGHT));

                // En fonction de la direction on modifie les coordonnées de x2 et y2 (bas droite)
                if(direction >= 0.5){
                    int distance = (int) ((Math.random() * (MainPerso.WIDTH))/4 +40);
                    x2 = x1 + distance;
                    y2 = y1 + Personnage.TAILLE_PERSO;
                } else {
                    int distance = (int) ((Math.random() * (MainPerso.HEIGHT))/3 +40);
                    x2 = x1 + Personnage.TAILLE_PERSO;
                    y2 = y1 + distance;
                }

                // On parcours un point sur 15 (car tout nos objet font 20 point minimum) autour et dans le futur mur et on les teste
                // De cette manière il y aura forcément la place pour le posonnage pour passer entre deux murs
                for (int i = x1 - 21; i < x2 + 21; i+=15) {
                    for (int j = y1 - 21; j < y2 + 21; j+=15) {
                        for (Element elt : elements2.getElements()) {
                            if (elt.estDedans(i,j,20)){
                                possible = false;
                                break;
                            }
                        }
                    }
                }
            }

            // creation du mur et ajout une fois qu'on a une combinaison de coordonnées possible
            Mur m = new Mur(new Couple(x1,y1),new Couple(x2,y2));
            murs.ajouterElement(m);
            elements2.ajouterElement(m);

        }



        return murs;
    }
}

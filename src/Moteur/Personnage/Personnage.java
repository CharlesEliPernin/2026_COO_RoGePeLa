package Moteur.Personnage;

import Moteur.moteurJeu.Commande;

/**
 * Classe personnage qui gère les coordonnées et déplacements du personnage
 */
public class Personnage {
    private int x;
    private int y;

    /**
     * Constructeur qui initialise les coordonnées du personnage par défaut à (500,360)
     */
    public Personnage(){
        this.x = 500;
        this.y = 360;
    }

    /**
     * Déplace le personnage en fonction de la commande donnée. Le mouvement est
     * conditionné par la possibilité de déplacement vérifiée via la liste des éléments.
     *
     * @param c L'objet Commande contenant les instructions de direction (haut, bas, gauche, droite).
     * @param elements La liste des éléments présents dans l'environnement du jeu utilisée pour vérifier
     *                 si le déplacement est possible.
     */
    public void deplacer(Commande c, ListeElements elements){
        int xSuivant = x;
        int ySuivant = y;

        //On prévoit de modifier les coordonnées en fonction de la commande
        if(c.droite){
            xSuivant+=DessinPerso.TAILLE/2;
        } else if(c.gauche){
            xSuivant-=DessinPerso.TAILLE/2;
        } else if (c.haut){
            ySuivant-=DessinPerso.TAILLE/2;
        } else if (c.bas){
            ySuivant+=DessinPerso.TAILLE/2;
        }
        // Si le déplacement est possible alors on remplace les coordonnées actuelles par les nouvelles
        if (Deplacement.deplacementPossible(xSuivant, ySuivant, elements)){
            x = xSuivant;
            y = ySuivant;
        }


    }

    /**
     * Guetteur
     *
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
}

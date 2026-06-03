package Moteur.ZeldiabloJeu.Modele;

import Moteur.MainPerso;
import Moteur.moteurJeu.Commande;

/**
 * monstre
 */
public class Monstre extends Vivant{
    public static final int TAILLE_MONSTRE = 40;
    /**
     * constructeur
     * @param c1 1er couple de coordonnees
     * @param c2 2eme couple de coordonnees
     */
    public Monstre(Couple c1, Couple c2){
        super(c1,c2,5,1);
    }




    public void deplacer(Commande c, ListeElements elements){}


}

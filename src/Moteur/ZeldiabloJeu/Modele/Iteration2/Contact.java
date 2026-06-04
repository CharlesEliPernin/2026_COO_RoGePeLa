package Moteur.ZeldiabloJeu.Modele.Iteration2;

import Moteur.ZeldiabloJeu.Modele.Iteration1.Element;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Personnage;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Monstre;

public class Contact {
    /**
     * Gère le contact entre un etre vivant et un objet dans lequel il veut se déplacer
     * @param elt la cible
     * @param v l'objet qui se déplace
     */
    public static void contact(Element elt, Vivant v){
        // Si le personnage rentre dans une case piégée il subit des dégats et on change le status de la case
        if (elt instanceof CasePiegee casePiegee){
            if(! (v instanceof Monstre)) {
                if (casePiegee.getActive()) {
                    v.subirDegat(1);
                    casePiegee.activer();
                }
            }
        }
        // Sinon si le personnage rentre dans un monstre les deux se frappent
        else if (elt instanceof Monstre monstre){
            if(! (v instanceof Monstre)){
                if(monstre.estVivant()){
                    v.subirDegat(monstre.getDegats());
                    monstre.subirDegat(v.getDegats());
                    if(!monstre.estVivant()){
                        monstre.setTraversable(true);
                    }
                }
            }

        // Sinon si le personnage prend l'amulette : il la prend
        } else if (elt instanceof Amulette amulette){
            if(! (v instanceof Monstre)) {
                if (v instanceof Personnage personnage) {
                    personnage.setAmulette(true);
                }
            }
        }
        // Sinon si il a l'amulette et la pose : il la pose
        else if(elt instanceof Depot depot){
            if(v instanceof Personnage personnage){
                depot.depose(personnage);
            }

        }

    }
}

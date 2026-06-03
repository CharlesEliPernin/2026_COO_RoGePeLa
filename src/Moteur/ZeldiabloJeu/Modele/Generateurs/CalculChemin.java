package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.ZeldiabloJeu.Modele.Couple;
import Moteur.ZeldiabloJeu.Modele.Deplacement;
import Moteur.ZeldiabloJeu.Modele.Monstre;
import Moteur.ZeldiabloJeu.Modele.Personnage;

import java.util.ArrayList;

public class CalculChemin {

    public static ArrayList<Couple> calculerChemin(Personnage p, Monstre m){
        ArrayList<Couple> chemin = new ArrayList<>();
        boolean cheminTrouvee = false;
        Monstre MonstreTemp = new Monstre(m.getCouples()[0],m.getCouples()[1]);

        while(!cheminTrouvee){
            String choix = focus(p,m);










        }

        return chemin;
    }

    private static String focus(Personnage p, Monstre m){
        String retour = "";
        int xM = m.getX();
        int yM = m.getY();
        int xP = p.getX();
        int yP = p.getY();

        if( Math.abs(xP - xM) > Math.abs(yP - yM)){
            if (xP < xM){
                retour = "gauche";
            }else retour = "droite";
        }else if( Math.abs(xP - xM) < Math.abs(yP - yM)){
            if (yP < yM){
                retour = "haut";
            }else retour = "bas";
        }else if(Math.abs(xP - xM) == Math.abs(yP - yM)){
            if (xP < xM){
                retour = "gauche";
            }else retour = "droite";

        }

        return retour;
    }


}

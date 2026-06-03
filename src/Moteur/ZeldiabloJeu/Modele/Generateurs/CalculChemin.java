package Moteur.ZeldiabloJeu.Modele.Generateurs;

import Moteur.ZeldiabloJeu.Modele.*;

import java.util.ArrayList;

public class CalculChemin {

    public static ArrayList<Couple> calculerChemin(Personnage p, Monstre m, ListeElements all) {
        ArrayList<Couple> chemin = new ArrayList<>();
        boolean cheminTrouvee = false;
        Monstre monstreTemp = new Monstre(m.getCouples()[0], m.getCouples()[1]);

        while (!cheminTrouvee) {
            String choix = focus(p, m);
            switch (choix) {
                case "haut":
                    monstreTemp.setY(monstreTemp.getY()-Deplacement.deplacementVersMur(monstreTemp,p,all,choix,Monstre.TAILLE_MONSTRE));
                    break;
                case "bas":
                    monstreTemp.setY(monstreTemp.getY()+Deplacement.deplacementVersMur(monstreTemp,p,all,choix,Monstre.TAILLE_MONSTRE));
                    break;
                case "gauche":
                    monstreTemp.setX(monstreTemp.getX()-Deplacement.deplacementVersMur(monstreTemp,p,all,choix,Monstre.TAILLE_MONSTRE));
                    break;
                case "droite":
                    monstreTemp.setX(monstreTemp.getX()+Deplacement.deplacementVersMur(monstreTemp,p,all,choix,Monstre.TAILLE_MONSTRE));
                    break;

            }
            int x = monstreTemp.getX();
            int y = monstreTemp.getY();
            chemin.addFirst(new Couple(x,y));

            if(choix.equals("bas") || choix.equals("haut")){
                while(monstreTemp.estDedans(monstreTemp.getX(), monstreTemp.getY()-2,Monstre.TAILLE_MONSTRE) || monstreTemp.estDedans(monstreTemp.getCouples()[1].getX(),monstreTemp.getCouples()[1].getY()+2,Monstre.TAILLE_MONSTRE)) {
                    String choix2 = focusDG(p,m);
                    switch (choix2) {
                        case "droite":
                            monstreTemp.setX(monstreTemp.getX()+1);
                            break;
                        case "gauche":
                            monstreTemp.setX(monstreTemp.getX()-1);
                            break;
                    }
                }
            }
            else if(choix.equals("gauche") || choix.equals("droite")){
                String choix2 = focusHB(p,m);
                while(monstreTemp.estDedans(monstreTemp.getX()-2, monstreTemp.getY(),Monstre.TAILLE_MONSTRE) || monstreTemp.estDedans(monstreTemp.getCouples()[1].getX()+2,monstreTemp.getCouples()[1].getY(),Monstre.TAILLE_MONSTRE)) {
                    switch (choix2) {
                        case "haut":
                            monstreTemp.setX(monstreTemp.getY()-1);
                            break;
                        case "bas":
                            monstreTemp.setX(monstreTemp.getY()+1);
                            break;
                    }
                }
            }
            x = monstreTemp.getX();
            y = monstreTemp.getY();
            chemin.addFirst(new Couple(x,y));

            if(monstreTemp.estDedans(p.getX(),p.getY(),Monstre.TAILLE_MONSTRE)){
                cheminTrouvee = true;
            }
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

    public static String focusDG(Personnage p, Monstre m){
        String retour = "";
        int xM = m.getX();
        int xP = p.getX();

        if (xM<xP){
            retour = "droite";
        }else if (xM>xP) retour = "gauche";
        else retour = "gauche";

        return retour;
    }

    public static String focusHB(Personnage p, Monstre m){
        String retour = "";
        int yM = m.getY();
        int yP = p.getY();

        if (yM<yP){
            retour = "bas";
        }else if (yM>yP) retour = "bas";
        else retour = "haut";

        return retour;
    }

}


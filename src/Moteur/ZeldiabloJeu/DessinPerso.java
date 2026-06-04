package Moteur.ZeldiabloJeu;

import Moteur.MainPerso;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Couple;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Element;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Monstre;
import Moteur.ZeldiabloJeu.Modele.Iteration1.Personnage;
import Moteur.ZeldiabloJeu.Modele.Iteration2.Amulette;
import Moteur.ZeldiabloJeu.Modele.Iteration2.CasePiegee;
import Moteur.ZeldiabloJeu.Modele.Iteration2.Depot;
import Moteur.moteurJeu.DessinJeu;

import java.awt.*;
import java.awt.image.BufferedImage;

public class DessinPerso implements DessinJeu {


    JeuPerso jeu;

    /**
     * constructeur d'un dessin
     *
     * @param j jeu que l'on souhaite dessiner a chaque iteration
     */
    public DessinPerso(JeuPerso j) {
        this.jeu = j;
    }

    @Override
    /**
     * methode dessiner appelee par le moteur de jeu
     *
     * @param image
     *            image dans laquelle dessiner, cette image est fournie par le
     *            moteur
     */
    public void dessiner(BufferedImage image) {
        // recupere un objet graphics sur l'image
        // c'est l'equivalent d'un crayon avec lequel on peut dessiner
        Graphics2D g = (Graphics2D) image.getGraphics();

        // dessine l'image a afficher avec les primitives de graphics2D
        Personnage perso = jeu.getPerso();

        //dessine les murs
        g.setColor(Color.BLACK);
        for (Element elt : jeu.getMurs().getElements()) {

            g.fillRect(elt.getCouples()[0].getX(), elt.getCouples()[0].getY(), elt.getCouples()[1].getX() - elt.getCouples()[0].getX(), elt.getCouples()[1].getY() - elt.getCouples()[0].getY());
        }



        //dessine les cases piégées
        for (Element elt : jeu.getCasesPieges().getElements()) {
            if (((CasePiegee) elt).getActive()) {
                g.setColor(new Color(122, 90, 26));
                g.fillRect(elt.getCouples()[0].getX(), elt.getCouples()[0].getY(), elt.getCouples()[1].getX() - elt.getCouples()[0].getX(), elt.getCouples()[1].getY() - elt.getCouples()[0].getY());
            } else {
                g.setColor(Color.RED);
                for(Couple c : ((CasePiegee) elt).getSang()){
                    g.drawOval(c.getX(), c.getY(), 2, 2);
                }
            }
        }

        //dessine les monstres
        g.setColor(Color.RED);
        for (Element elt : jeu.getMonstres().getElements()) {
            if(((Monstre)elt).estVivant()){
                g.fillOval(elt.getCouples()[0].getX(), elt.getCouples()[0].getY(), Monstre.TAILLE_MONSTRE, Monstre.TAILLE_MONSTRE );
                g.drawString(Integer.toString(((Monstre) elt).getVie()), elt.getCouples()[0].getX(), elt.getCouples()[0].getY());
            } else {
                for (Couple c : ((Monstre) elt).getSang()) {
                    g.drawOval(c.getX(), c.getY(), 2, 2);
                }
            }

        }

        //dessine l'amulette
        g.setColor(Color.GREEN);
        if (!perso.getAmulette()) {
            Amulette amulette = (Amulette) jeu.getAmulette();
            g.fillOval(amulette.getCouples()[0].getX(), amulette.getCouples()[0].getY(), Amulette.TAILLE_AMULETTE, Amulette.TAILLE_AMULETTE);
        } else {
            g.fillOval(perso.getX1()+Personnage.TAILLE_PERSO, perso.getY1()-Personnage.TAILLE_PERSO/2, 12,12);
            g.setColor(new Color(0,255,0,100));
            Depot depot = (Depot) jeu.getDepot();
            g.fillOval(depot.getCouples()[0].getX(), depot.getCouples()[0].getY(), Amulette.TAILLE_AMULETTE, Amulette.TAILLE_AMULETTE);
        }

        //dessine depot



        // dessine le joueur
        g.setColor(Color.blue);
        if (perso.estVivant()) {
            g.fillOval(perso.getX1(), perso.getY1(), Personnage.TAILLE_PERSO, Personnage.TAILLE_PERSO);
            g.setColor(Color.BLACK);
            if (perso.getY1() <= 25) {
                g.setColor(Color.WHITE);
            }
            g.drawString(Integer.toString(perso.getVie()), perso.getX1(), perso.getY1());
        }


        if (jeu.etreFini()) {
            g.setColor(Color.WHITE);
            g.fillRect(MainPerso.WIDTH /2 -30, MainPerso.HEIGHT/3, MainPerso.WIDTH/2,MainPerso.HEIGHT/4);
            g.setFont(new Font("Serif", Font.BOLD, 100));
            g.setColor(Color.BLACK);
            if (!perso.estVivant()) {
                // gameOver
                g.drawString("GAME OVER", MainPerso.WIDTH / 2, MainPerso.HEIGHT / 2);
            } else {
                // Victory
                g.drawString("VICTORY", MainPerso.WIDTH / 2, MainPerso.HEIGHT / 2);
            }
        }

        //affichage
        g.dispose();
    }
}


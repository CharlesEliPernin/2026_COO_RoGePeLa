package Moteur;

import Moteur.ZeldiabloJeu.DessinPerso;
import Moteur.ZeldiabloJeu.JeuPerso;
import Moteur.moteurJeu.MoteurGraphique;

import java.util.Scanner;

public class MainPerso {
    public static final int WIDTH = 1400;
    public static final int HEIGHT = 720;

    public static void main(String[] args) throws InterruptedException {

        JeuPerso jeu = new JeuPerso();
        DessinPerso dessin = new DessinPerso(jeu);


        MoteurGraphique mg = new MoteurGraphique(jeu, dessin);

        mg.lancerJeu(MainPerso.WIDTH,MainPerso.HEIGHT);

        System.out.println("Fin du Jeu - appuyer sur entree");
        Scanner sc=new Scanner(System.in);
        sc.nextLine();
        System.exit(1);


    }
}

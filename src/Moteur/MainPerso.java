package Moteur;

import Moteur.Personnage.DessinPerso;
import Moteur.Personnage.JeuPerso;
import Moteur.Personnage.Personnage;
import Moteur.moteurJeu.MoteurGraphique;

import java.util.Scanner;

public class MainPerso {
    public static void main(String[] args) throws InterruptedException {

        JeuPerso jeu = new JeuPerso();
        DessinPerso dessin = new DessinPerso(jeu);

        MoteurGraphique mg = new MoteurGraphique(jeu, dessin);

        mg.lancerJeu(1000,700);

        System.out.println("Fin du Jeu - appuyer sur entree");
        Scanner sc=new Scanner(System.in);
        sc.nextLine();
        System.exit(1);


    }
}

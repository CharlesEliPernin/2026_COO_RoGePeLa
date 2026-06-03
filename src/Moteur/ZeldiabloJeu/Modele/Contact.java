package Moteur.ZeldiabloJeu.Modele;

public class Contact {
    public static void contact(Element elt, Personnage j){

        if (elt instanceof CasePiegee casePiegee){
            if(casePiegee.getActive()){
                j.subirDegat(1);
                casePiegee.activer();
            }
        }else if (elt instanceof Monstre monstre){

            if(monstre.estVivant()){
                j.subirDegat(monstre.getDegats());
                monstre.subirDegat(j.getDegats());
                if(!monstre.estVivant()){
                    monstre.setTraversable(true);
                }
            }
        } else if (elt instanceof Amulette amulette){
            j.setAmulette(true);
        } else if(elt instanceof Depot depot){
            depot.depose(j);
        }

    }
}

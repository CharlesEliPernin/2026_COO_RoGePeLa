package Moteur.ZeldiabloJeu.Modele;

public class Contact {
    public static void contact(Element elt, Vivant v){

        if (elt instanceof CasePiegee casePiegee){
            if(! (v instanceof Monstre)) {
                if (casePiegee.getActive()) {
                    v.subirDegat(1);
                    casePiegee.activer();
                }
            }
        }else if (elt instanceof Monstre monstre){
            if(! (v instanceof Monstre)){
                if(monstre.estVivant()){
                    v.subirDegat(monstre.getDegats());
                    monstre.subirDegat(v.getDegats());
                    if(!monstre.estVivant()){
                        monstre.setTraversable(true);
                    }
                }
            }


        } else if (elt instanceof Amulette amulette){
            if(! (v instanceof Monstre)) {
                if (v instanceof Personnage personnage) {
                    personnage.setAmulette(true);
                }
            }

        } else if(elt instanceof Depot depot){
            if(v instanceof Personnage personnage){
                depot.depose(personnage);
            }

        }

    }
}

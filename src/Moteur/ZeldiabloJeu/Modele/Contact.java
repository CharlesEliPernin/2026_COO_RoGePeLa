package Moteur.ZeldiabloJeu.Modele;

public class Contact {
    public static void contact(Element elt, Personnage j){

        if (elt instanceof CasePiegee){
            CasePiegee casePiegee = (CasePiegee) elt;
            if(casePiegee.getActive()){
                j.subirDegat();
                casePiegee.activer();
            }
        }

    }
}

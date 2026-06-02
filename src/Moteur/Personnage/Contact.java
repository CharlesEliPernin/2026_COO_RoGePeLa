package Moteur.Personnage;

public class Contact {
    public static void contact(Element elt, Personnage j){
        System.out.println(j.getVie());
        if (elt instanceof CasePiegee){
            CasePiegee casePiegee = (CasePiegee) elt;
            if(casePiegee.getActive()){
                j.subirDegat();
                casePiegee.activer();
            }
        }

    }
}

package Moteur.Personnage;

public class Contact {
    public static void contact(Element elt, Personnage j){
        System.out.println("A");
        System.out.println("Type réel : " + elt.getClass().getName());
        if (elt instanceof CasePiegee){
            System.out.println("B");
            CasePiegee casePiegee = (CasePiegee) elt;
            if(casePiegee.getActive()){
                j.subirDegat();
                casePiegee.activer();
            }
        }

    }
}

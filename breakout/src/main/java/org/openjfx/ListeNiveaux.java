package org.openjfx;
import java.util.ArrayList;

public class ListeNiveaux {
    private static int nbNiveaux=10;
    private static ArrayList<Niveaux> listNiv = new ArrayList<Niveaux>();

    public ListeNiveaux(){
        for(int i=0;i<nbNiveaux;i++){
            listNiv.add(new Niveaux(i+1));
        }
        listNiv.get(0).unlocked();
    }

    public Niveaux getNiveaux(int niv){
        return listNiv.get(niv);
    }

    public int getSize(){
        return listNiv.size();
    }
}

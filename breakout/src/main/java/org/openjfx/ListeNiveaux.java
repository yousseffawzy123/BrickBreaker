package org.openjfx;

import java.util.ArrayList;

public class ListeNiveaux {
    private static int nbNiveaux = 10;
    private static ArrayList<Niveaux> listNiv = new ArrayList<Niveaux>();

    public ListeNiveaux() {
        for (int i = 0; i < nbNiveaux; i++) {
            listNiv.add(new Niveaux(i + 1));
        }
    }

    public Niveaux getNiveaux(int niv) {
         if (niv >= 0 && niv < listNiv.size()) {
        return listNiv.get(niv);
    }
    return null;
    }

    public int getSize() {
        return listNiv.size();
    }
}


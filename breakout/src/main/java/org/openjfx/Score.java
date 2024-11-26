package org.openjfx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Score {
    private static final String SCOREfichier = "scores.txt";

    public static List<Integer> ajoutScores() {
        List<Integer> scores = new ArrayList<>();
        File fichier = new File(SCOREfichier);

        if(fichier.exists()) {
            try (BufferedReader lecture = new BufferedReader(new FileReader(SCOREfichier))) {; //classe bufferedReaderufferedReader va permettre de lire le fichier score
                String ligne;
                while((ligne = lecture.readLine()) != null) { //on lit chaque ligne jusqu'a la fin
                    scores.add(Integer.parseInt(ligne)); //et on ajoute à la liste des scores
                }
            } catch (IOException exception) {
                System.err.println("Erreur lecture : " + exception.getMessage()); //si ya erreur on lance une exception
            }
        } 
        return scores;
    }

    public static void sauveScores(List<Integer> scores) {
        File fichier = new File(SCOREfichier);

        try {
            if (!fichier.exists()) {
                fichier.createNewFile();
            }

            try (BufferedWriter ecrit = new BufferedWriter(new FileWriter(SCOREfichier))){
                for (Integer score : scores) {
                    ecrit.write(score.toString()); //ecriture score qui sont dans la liste
                    ecrit.newLine(); //ligne suiv
                }
            }
            
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde score : " + e.getMessage());
        }
    }
}


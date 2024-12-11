package org.openjfx;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class Score {
    

    private static final String SCOREfichier = "scores.json";
    private static final Gson gson = new Gson();

    public static List<Integer> ajoutScores() {
        List<Integer> scores = new ArrayList<>();
        File fichier = new File(SCOREfichier);

        if(fichier.exists()) {
            try (BufferedReader lecture = new BufferedReader(new FileReader(SCOREfichier))) { //classe bufferedReaderufferedReader va permettre de lire le fichier score
                
                Type scoreListType = new TypeToken<List<Integer>>(){}.getType(); 
                scores = gson.fromJson(lecture, scoreListType); //converti fichier json en liste entier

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
                gson.toJson(scores, ecrit);
            }
            
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde score : " + e.getMessage());
        }
    }
}


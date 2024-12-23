package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ScoreTest {
    private static final String SCORE_FICHIER_TEST="scoresTest.json";
    private File scoreFichier;

    @BeforeEach
    void setUp() { //avt chaque début de test, on s'assure d'utiliser un nv fichier
        scoreFichier=new File(SCORE_FICHIER_TEST);
        if(scoreFichier.exists()) {
            scoreFichier.delete();
        }
    }


    @AfterEach
    void effacer() {
        if(scoreFichier.exists()) { //suppression du fichier de test apres la fin de chaque test
            scoreFichier.delete();
        }
    }

    @Test
    void testAjoutScores(){
        List<Integer> scores = new ArrayList<>();
        scores.add(10);
        scores.add(100);
        scores.add(1000);
        Score.sauveScores(scores);

        List<Integer> readScores = Score.ajoutScores();

        assertEquals(3, readScores.size()); //nb de scores enregistrés, bien égal à 3
        for (int i = 0; i < scores.size(); i++) {
            assertEquals(scores.get(i), readScores.get(i));
        }
    }

    @Test
    void testSauveScores() {
        List<Integer> scores = new ArrayList<>();
        scores.add(10);
        scores.add(100);
        scores.add(1000);
        Score.sauveScores(scores);

        File fichier = new File(SCORE_FICHIER_TEST);

        assertTrue(fichier.exists());

        List<Integer> readScores =Score.ajoutScores();
        System.out.println("Scores lus : " + readScores);
        
        assertEquals(3, readScores.size()); //nb de scores enregistrés, bien égal à 3
        for (int i = 0; i < scores.size(); i++) {
            assertEquals(scores.get(i), readScores.get(i), "Le score à l'index " + i + " ne correspond pas");
        }
    }

    @Test
    void testAjoutScoresExisteDeja() {
        List<Integer> scoresInitial = new ArrayList<>();
        scoresInitial.add(10);
        scoresInitial.add(100);
        Score.sauveScores(scoresInitial);

        List<Integer> nvScores = new ArrayList<>();
        nvScores.add(20);
        nvScores.add(200);

        List<Integer> scores= Score.ajoutScores();
        scores.addAll(nvScores); //on ajout les nvx scores aux scores existants
        Score.sauveScores(scores);

        List<Integer> readScores = Score.ajoutScores();

        assertEquals(4, readScores.size());
        for (int i = 0; i < scores.size(); i++) {
            assertEquals(scores.get(i), readScores.get(i));
        }
    }

    @Test
    void testAjoutScoresVide() { //test avc une liste vide
        List<Integer> scores = new ArrayList<>();
        Score.sauveScores(scores);
        List<Integer> readScores = Score.ajoutScores();
        assertEquals(0, readScores.size());
    }
}

package org.openjfx;

import java.util.HashMap;
import java.util.Map;

public class EtatMulti extends Etat {
    private GameStage gameStage; //me permettra de pourvoir faire appel a la methode dans gagne 
    private Map<String, Integer> scores; 
    private String gagnant; 

    public EtatMulti(GameStage gameStage) {
        super(gameStage);
        this.gameStage = gameStage; 
        this.scores = new HashMap<>();
        this.gagnant = null;
    }

// pr initaliser ou mettre a jour le score de mon joueur 
    public void setScore(String playerName, int score) {
        scores.put(playerName, score);
    }

    public int getScore(String playerName) {
        return scores.getOrDefault(playerName, 0);
    }


    public void verifierGagnant() { 
        //recup nom joeurs 
        String[] players = scores.keySet().toArray(new String[0]);
        String joueur1 = players[0];
        String joueur2 = players[1];
    
        //stock dans les variable entiere 
        int score1 = scores.get(joueur1);
        int score2 = scores.get(joueur2);
    
        if (score1 > score2) {
            gagnant = joueur1;
            new Gagne(gameStage).gagneMulti(gagnant, score1);

                } else if (score2 > score1) {
            gagnant = joueur2;
            new Gagne(gameStage).gagneMulti(gagnant, score1);
                } else {
            new Gagne(gameStage).gagneEgal(score1);// on choisi score qu'on veut c'est les memes

        }
    }
    

    public String getGagnant() {
        return gagnant;
    }

    public Map<String, Integer> getScores() {
        return scores;
    }
}

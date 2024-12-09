package org.openjfx;

public class Etat {
    private boolean gagne;
    private boolean perdu;
    private GameStage gameStage;
    private int score;

    public Etat(GameStage gameStage) {
        // Initialisation des états et récupération du score
        this.gameStage = gameStage;
        this.gagne = false;
        this.perdu = false;
        this.score = 0; // Initialiser le score à 0 ou récupérer le score actuel
    }

    public boolean isGagne() {
        return gagne;
    }

    public void setGagne(boolean gagne) {
        this.gagne = gagne;
        verifierEtat();
    }

    public boolean isPerdu() {
        return perdu;
    }

    public void setPerdu(boolean perdu) {
        this.perdu = perdu;
        verifierEtat();
    }

    // Méthode pour mettre à jour l'état du jeu en fonction des conditions
    public void verifierEtat() {
        if (gagne) {
            new Gagne(gameStage).gagne(score); // pour appeler gagne
        } else if (perdu) {
            // appel a la fonction perdu
        }
    }
}

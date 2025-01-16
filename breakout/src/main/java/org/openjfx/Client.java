package org.openjfx;

import java.io.*;
import java.net.*;
import javafx.application.Platform;

public class Client {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private Thread messageListener;
    private BreakOut game;

    public Client(String host, int port, BreakOut game) throws IOException {
        this.game = game;
        socket = new Socket(host, port);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        // Démarrer le thread de réception des messages
        messageListener = new Thread(this::listenForMessages);
        messageListener.start();
    }
    
    private void listenForMessages() {
        try {
            while (!socket.isClosed()) {
                String message = in.readLine();
                if (message == null) break;
                
                System.out.println("Received message: " + message); // Debug log
                
                Platform.runLater(() -> handleMessage(message));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void handleMessage(String message) {
        if (game != null && message != null) {
            try {
                if (message.startsWith("etatJeu:")) {
                    String[] parts = message.split(":");
                    if (parts.length >= 15) {  // Make sure we have all components
                        double racketX1 = Double.parseDouble(parts[1]);
                        double racketX2 = Double.parseDouble(parts[2]);
                        double ballX1 = Double.parseDouble(parts[3]);
                        double ballY1 = Double.parseDouble(parts[4]);
                        double ballX2 = Double.parseDouble(parts[5]);
                        double ballY2 = Double.parseDouble(parts[6]);
                        int score1 = Integer.parseInt(parts[7]);
                        int score2 = Integer.parseInt(parts[8]);
                        int vie1 = Integer.parseInt(parts[9]);
                        int vie2 = Integer.parseInt(parts[10]);
                        int ballStrength1 = Integer.parseInt(parts[11]);
                        int ballStrength2 = Integer.parseInt(parts[12]);
                        int timeLeft = Integer.parseInt(parts[13]);
                        int niveau = Integer.parseInt(parts[14]);

                        game.mettreAJourDepuisEtat(racketX1, racketX2, 
                                                 ballX1, ballY1, 
                                                 ballX2, ballY2,
                                                 score1, score2,
                                                 vie1, vie2,
                                                 ballStrength1, ballStrength2,
                                                 timeLeft, niveau);
                    }
                } else if (message.startsWith("PLAYER_NUMBER:")) {
                    String[] parts = message.split(":");
                    if (parts.length >= 2) {
                        int num = Integer.parseInt(parts[1]);
                        game.setNumJoueur(num);
                    }
                } else if (message.equals("START_GAME")) {
                    game.setGameStarted(true);
                }
            } catch (Exception e) {
                System.err.println("Error handling message: " + message);
                e.printStackTrace();
            }
        }
    }

    public void envoyerAction(String action, int playerNumber) {
        if (socket != null && !socket.isClosed()) {
            out.println("action:" + action + ":" + playerNumber);
            out.flush();
        }
    }

    public String recevoirEtatJeu() throws IOException {
        return in.readLine();
    }

    public void fermer() throws IOException {
        if (socket != null) {
            socket.close();
        }
        if (in != null) {
            in.close();
        }
        if (out != null) {
            out.close();
        }
    }
}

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
                    game.mettreAJourDepuisEtat(message);
                } else if (message.startsWith("PLAYER_NUMBER:")) {
                    String[] parts = message.split(":");
                    if (parts.length >= 2) {
                        int num = Integer.parseInt(parts[1]);
                        game.setNumJoueur(num);
                    }
                }
            } catch (Exception e) {
                System.err.println("Error handling message: " + message);
                e.printStackTrace();
            }
        }
    }

    public void envoyerAction(String action, int playerNumber) {
        out.println("action:" + action + ":" + playerNumber);
    }

    public String recevoirEtatJeu() throws IOException {
        return in.readLine();
    }

    public void fermer() throws IOException {
        socket.close();
    }
}

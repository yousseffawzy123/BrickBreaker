package org.openjfx;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class BreakOutClient {
    private String serverAddress;
    private int port;
    private PrintWriter out;
    private BufferedReader in;
    private BreakOut game;
    private Socket socket;
    private boolean isConnected = false;

    public BreakOutClient(String serverAddress, int port, BreakOut game) {
        this.serverAddress = serverAddress;
        this.port = port;
        this.game = game;
        connectToServer();
    }

    private void connectToServer() {
        try {
            socket = new Socket(serverAddress, port);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            isConnected = true;
            System.out.println("Connexion réussie au serveur.");
            listenForMessages();
        } catch (IOException e) {
            System.err.println("Erreur de connexion au serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void listenForMessages() {
        new Thread(() -> {
            try {
                String message;
                while (isConnected && (message = in.readLine()) != null) {
                    handleServerMessage(message);
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la réception du message : " + e.getMessage());
                disconnect();
            }
        }).start();
    }

    private void handleServerMessage(String message) {
        if (message.startsWith("GAME_STATE:")) {
            String gameState = message.substring("GAME_STATE:".length());
            game.mettreAJourDepuisEtat(gameState);
        } else if (message.startsWith("PLAYER_NUMBER:")) {
            int playerNumber = Integer.parseInt(message.substring("PLAYER_NUMBER:".length()));
            // mettre le numero de joueur dans le jeu
            game.setNumJoueur(playerNumber);
        } else if (message.equals("START_GAME")) {
            game.setGameStarted(true);
        }
    }

    public void sendGameState(String gameState) {
        send("GAME_STATE:" + gameState);
    }

    public void sendPlayerAction(String action) {
        send("ACTION:" + action);
    }

    public void send(String message) {
        if (isConnected && out != null) {
            out.println(message);
            out.flush();
        }
    }

    public void disconnect() {
        isConnected = false;
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            System.err.println("Erreur lors de la déconnexion : " + e.getMessage());
        }
    }

    public boolean isConnected() {
        return isConnected;
    }

    public static void main(String[] args) {
        String serverAddress = "127.0.0.1";
        int port = 12345;
        BreakOut game = new BreakOut();
        BreakOutClient client = new BreakOutClient(serverAddress, port, game);
    }
}

package org.openjfx;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket socket;
    private BreakOutServer server;
    private PrintWriter out;
    private BufferedReader in;
    private boolean isConnected = true;
    private int playerNumber;

    public ClientHandler(Socket socket, BreakOutServer server) {
        this.socket = socket;
        this.server = server;
        try {
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (IOException e) {
            System.err.println("Erreur lors de l'initialisation des flux pour le client : " + e.getMessage());
            isConnected = false;
        }
    }


    

    private void handleClientMessage(String message) {
        if (message.startsWith("ACTION:")) {
            String action = message.substring("ACTION:".length());
            server.updateGame(playerNumber, action);
        }
    }

    public boolean sendMessage(String message) {
        if (!isConnected || out == null) {
            return false;
        }
        try {
            out.println(message);
            return !out.checkError();
        } catch (Exception e) {
            System.err.println("Erreur lors de l'envoi du message : " + e.getMessage());
            return false;
        }
    }

    public void setPlayerNumber(int number) {
        this.playerNumber = number;
        sendMessage("PLAYER_NUMBER:" + number);
    }

    private void disconnect() {
        isConnected = false;
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            System.err.println("Erreur lors de la déconnexion : " + e.getMessage());
        }
    }

    public void run() {
        try {
            while (isConnected) {
                String message = in.readLine();
                if (message == null) {
                    break;
                }
                
                // Gestion de toutes les actions 
                if (message.startsWith("action:")) {
                    String[] parts = message.split(":");
                    if (parts.length >= 3) {
                        String actionType = parts[1];
                        
                        switch (actionType) {
                            case "racketCollision":
                                if (parts.length >= 3) {
                                    int ballNum = Integer.parseInt(parts[2]);
                                    server.handleRacketCollision(ballNum);
                                }
                                break;
                                
                            case "collision":
                                if (parts.length >= 5) {
                                    int ballNum = Integer.parseInt(parts[2]);
                                    int row = Integer.parseInt(parts[3]);
                                    int col = Integer.parseInt(parts[4]);
                                    server.handleBrickCollision(ballNum, row, col);
                                }
                                break;
                                
                            default:
                                // Gestion des actions des joueurs
                                if (parts.length >= 3) {
                                    int playerNum = Integer.parseInt(parts[2]);
                                    server.updateGame(playerNum, actionType);
                                }
                                break;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture des messages: " + e.getMessage());
        } finally {
            disconnect();
        }
    }
}

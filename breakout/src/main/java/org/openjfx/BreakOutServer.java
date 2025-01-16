package org.openjfx;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.application.Platform;
import javafx.scene.canvas.GraphicsContext;

public class BreakOutServer {
    private ServerSocket serverSocket;
    private List<ClientHandler> clients = new ArrayList<>();
    private static final int width = 1024;
    private static final int height = 768;
    private final int brickRows = 8;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks;
    private boolean gameStarted = false;
    private int timeLeft = 300;
    private Random random = new Random();
    private int niveau;
    private ListeNiveaux listeNiv = new ListeNiveaux();
    private double racketWidth = 100;
    private int ballSize = 10;
    private int racketWidthInit = 50;

    int racketWidth1 = racketWidthInit; // largeur raquette J1
    private int racketWidth2 = racketWidthInit; // largeur raquette J2
    private int racketHeight = 10;
    private double racketXPos1 = width / 2;
    private double racketXPos2 = width / 2;
    private double racketYPos1 = height - 40;
    private double racketYPos2 = height - 40;
    private double ballXPos1 = width / 2;
    private double ballXPos2 = width / 2;
    private double ballYPos1 = height / 2;
    private double ballYPos2 = height / 2;
    private double ballXSpeed1 = 1;
    private double ballYSpeed1 = 1;
    private double ballXSpeed2 = 1;
    private double ballYSpeed2 = 1;
    private int score1 = 0;
    private int score2 = 0;
    private int vie1 = 3;
    private int vie2 = 3;
    private int ballStrength1 = 1;
    private int ballStrength2 = 1;

    public BreakOutServer(int port) throws IOException {
        try {
            System.out.println("Tentative de démarrage du serveur sur le port " + port);
            serverSocket = new ServerSocket(port);
            clients = new ArrayList<>();
            System.out.println("ServerSocket créé avec succès");
            
            // Initialiser l'état de base du jeu
            bricks = new Bricks[brickRows][brickCols];
            niveau = random.nextInt(10);
            System.out.println("État initial du jeu configuré");
            
            System.out.println("Serveur démarré avec succès sur le port " + port);
        } catch (IOException e) {
            System.err.println("Erreur lors de l'initialisation du serveur: " + e.getMessage());
            throw e;
        }
    }

    private void initializeGame() {
        ballXSpeed1 = 3;  
        ballYSpeed1 = 3;
        ballXSpeed2 = -3; 
        ballYSpeed2 = 3;
        resetPositions();
    }

    private void resetPositions() {
        ballXPos1 = width / 2;
        ballYPos1 = height / 2;
        ballXPos2 = width / 2;
        ballYPos2 = height / 2;
        racketXPos1 = width / 2;
        racketYPos1 = height - 40;
        racketXPos2 = width / 2;
        racketYPos2 = height - 40;
        vie1 = 3;
        vie2 = 3;
        ballStrength1 = 1;
        ballStrength2 = 1;
        score1 = 0;
        score2 = 0;
        timeLeft = 300;
    }

    public void start() {
        System.out.println("Démarrage de la boucle d'acceptation des clients...");

        new Thread(() -> {
            while (true) {
                try {
                    System.out.println("En attente de connexions clients...");
                    Socket socket = serverSocket.accept();
                    System.out.println("Nouveau client connecté depuis " + socket.getInetAddress());
                    
                    ClientHandler clientHandler = new ClientHandler(socket, this);
                    synchronized (clients) {
                        if (clients.size() < 2) {
                            clients.add(clientHandler);
                            int playerNumber = clients.size();
                            System.out.println("Client accepté comme joueur " + playerNumber);
                            clientHandler.sendMessage("PLAYER_NUMBER:" + playerNumber);
                            clientHandler.setPlayerNumber(playerNumber);
                            new Thread(clientHandler).start();
                        } else {
                            System.out.println("Client rejeté - nombre maximum de joueurs atteint");
                            socket.close();
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Erreur lors de l'acceptation d'un client: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }).start();

        // Démarrer la boucle de jeu
        new Thread(() -> {
            while (true) {
                try {
                    if (gameStarted && clients.size() == 2) {
                        updateGameState();
                    }
                    Thread.sleep(16); // ~60 FPS
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    private void updateGameState() {
        if (!gameStarted || clients.size() != 2) {
            return;
        }

        // Mettre à jour les positions de la balle avec les valeurs de vitesse actuelles
        ballXPos1 += ballXSpeed1;
        ballYPos1 += ballYSpeed1;
        ballXPos2 += ballXSpeed2;
        ballYPos2 += ballYSpeed2;

        // Vérifier les collisions avec les murs
        if (ballXPos1 <= 0 || ballXPos1 >= width - ballSize) {
            ballXSpeed1 = -ballXSpeed1;
        }
        if (ballYPos1 <= 0) {
            ballYSpeed1 = -ballYSpeed1;
        }
        
        if (ballXPos2 <= 0 || ballXPos2 >= width - ballSize) {
            ballXSpeed2 = -ballXSpeed2;
        }
        if (ballYPos2 <= 0) {
            ballYSpeed2 = -ballYSpeed2;
        }

        // Vérifier les collisions avec les raquettes
        checkRacketCollisions();
        
        // Vérifier si les balles tombent en dessous des raquettes
        if (ballYPos1 > height) {
            vie1--;
            resetBallPosition(1);
        }
        if (ballYPos2 > height) {
            vie2--;
            resetBallPosition(2);
        }

        broadcastGameState();
    }

    private void checkRacketCollisions() {
        // Collision avec raquette joueur 1
        if (ballYPos1 >= racketYPos1 - ballSize && 
            ballXPos1 >= racketXPos1 - ballSize && 
            ballXPos1 <= racketXPos1 + racketWidth1) {
            ballYSpeed1 = -ballYSpeed1;
        }
        
        // Collision avec raquette joueur 2
        if (ballYPos2 >= racketYPos2 - ballSize && 
            ballXPos2 >= racketXPos2 - ballSize && 
            ballXPos2 <= racketXPos2 + racketWidth2) {
            ballYSpeed2 = -ballYSpeed2;
        }
    }

    private void broadcastGameState() {
        String gameState = String.format("etatJeu:%f:%f:%f:%f:%f:%f:%d:%d:%d:%d:%d:%d:%d:%d",
            racketXPos1, racketXPos2,
            ballXPos1, ballYPos1,
            ballXPos2, ballYPos2,
            score1, score2,
            vie1, vie2,
            ballStrength1, ballStrength2,
            timeLeft, niveau);
            
        for (ClientHandler client : clients) {
            client.sendMessage(gameState);
        }
    }

    private void broadcastGameStart() {
        initializeGame(); // Initialiser les positions et les vitesses de la balle
        for (ClientHandler client : clients) {
            client.sendMessage("START_GAME");
        }
    }

    public void updateGame(int playerNum, String action) {
        double racketXPos = (playerNum == 1) ? racketXPos1 : racketXPos2;
        
        switch (action) {
            case "LEFT":
                racketXPos = Math.max(racketXPos - 20, 0);
                break;
            case "RIGHT":
                racketXPos = Math.min(racketXPos + 20, width - ((playerNum == 1) ? racketWidth1 : racketWidth2));
                break;
        }
        
        if (playerNum == 1) {
            racketXPos1 = racketXPos;
        } else {
            racketXPos2 = racketXPos;
        }
        broadcastGameState();
    }

    private void resetBallPosition(int playerNum) {
        if (playerNum == 1) {
            ballXPos1 = width / 2;
            ballYPos1 = height / 2;
            ballXSpeed1 = 3;
            ballYSpeed1 = 3;
        } else {
            ballXPos2 = width / 2;
            ballYPos2 = height / 2;
            ballXSpeed2 = -3;
            ballYSpeed2 = 3;
        }
    }

    public void handleBrickCollision(int ballNum, int row, int col) {
        if (row < 0 || row >= brickRows || col < 0 || col >= brickCols) {
            return;
        }
        if (bricks[row][col].getPresence()) {
            double ballXPos = (ballNum == 1) ? ballXPos1 : ballXPos2;
            double ballYPos = (ballNum == 1) ? ballYPos1 : ballYPos2;
            int ballStrength = (ballNum == 1) ? ballStrength1 : ballStrength2;
            double brickX = col * (brickWidth + 5);
            double brickY = row * (brickHeight + 5);
            
            if (ballXPos + ballSize >= brickX && ballXPos <= brickX + brickWidth && ballYPos + ballSize >= brickY &&    ballYPos <= brickY + brickHeight) {
                if (ballNum == 1) {
                    ballYSpeed1 = -ballYSpeed1;
                } else {
                    ballYSpeed2 = -ballYSpeed2;
                }
                
                if (bricks[row][col].getColor() != 5) { // verifier si la brick est cassable
                    if (bricks[row][col].getColor() - ballStrength < 0) {
                        bricks[row][col].setPresence(false);
                        if (bricks[row][col].getBonus()) {
                            bonus(ballNum);
                        }
                        if(ballNum == 1) {
                            score1 += 10;
                        }else {
                            score2 += 10;
                        }

                    }else{
                        bricks[row][col].setColor(bricks[row][col].getColor() - ballStrength);
    
                    }
                }
                broadcastGameState();
                
            }
        }
            

     
    }

    private void bonus(int joueur) {
        int bonusrand = random.nextInt(5);
        switch (bonusrand) {
            case 0: // ajoute 1 min au timer
                timeLeft += 60;
                break;
            case 1:// ajoute une vie
                if (joueur == 1) {
                    vie1++;
                } else {
                    vie2++;
                }
                break;
            case 2:// augmente la taille de la rackette
                if (joueur == 1) {
                    racketWidth1 += 50;
                } else {
                    racketWidth2 += 50;
                }
                break;
            case 3:// augmente la force de la balle
                if (joueur == 1) {
                    ballStrength1++;
                } else {
                    ballStrength2++;
                }
                break;
            case 4: // laser bonus (not implemented in server version)
                break;
        }
    }

    public void handleRacketCollision(int ballNum) {
        // Reverse ball vertical direction on racket hit
        if (ballNum == 1) {
            ballYSpeed1 = -ballYSpeed1;
        } else {
            ballYSpeed2 = -ballYSpeed2;
        }
        
        // Broadcast updated game state
        broadcastGameState();
    }

    class ClientHandler implements Runnable {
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

        @Override
        public void run() {
            try {
                String message;
                while (isConnected && (message = in.readLine()) != null) {
                    handleClientMessage(message);
                }
            } catch (IOException e) {
                System.err.println("Erreur de communication avec le client : " + e.getMessage());
            } finally {
                disconnect();
            }
        }

        private void handleClientMessage(String message) {
            if (message.startsWith("action:")) {
                String[] parts = message.split(":");
                if (parts.length >= 3) {
                    String action = parts[1];
                    
                    if (action.equals("ready")) {
                        System.out.println("Joueur " + playerNumber + " est prêt");
                        if (clients.size() == 2) {
                            gameStarted = true;
                            broadcastGameStart();
                            initializeGame(); // Démarrer le mouvement de la balle
                            System.out.println("Démarrage de la partie");
                        }
                    } else if (action.startsWith("deplacerRaquette")) {
                        try {
                            double newPos = Double.parseDouble(parts[2]);
                            if (playerNumber == 1) {
                                racketXPos1 = newPos;
                            } else {
                                racketXPos2 = newPos;
                            }
                            broadcastGameState();
                        } catch (NumberFormatException e) {
                            System.err.println("Position invalide reçue: " + parts[2]);
                        }
                    } else {
                        server.updateGame(playerNumber, action);
                    }
                }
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
    }

    public static void main(String[] args) {
        try {
            
            Platform.startup(() -> {});
            
            System.out.println("Démarrage du serveur BreakOut...");
            BreakOutServer server = new BreakOutServer(12345);
            System.out.println("Serveur créé, démarrage du service...");
            server.start();
            System.out.println("Serveur démarré et en attente de connexions");
        } catch (Exception e) {
            System.err.println("Erreur fatale lors du démarrage du serveur:");
            e.printStackTrace();
            System.exit(1);
        }
    }
}

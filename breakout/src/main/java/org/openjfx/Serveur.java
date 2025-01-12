package org.openjfx;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class Serveur {
    private ServerSocket serverSocket;
    private List<ServeurClientHandler> clients = new ArrayList<>();
    private Niveaux niveauActuel;
    private int scoreJ1 = 0;
    private int scoreJ2 = 0;

    public Serveur(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        niveauActuel = new Niveaux(1); 
    }

    public void demarrer() {
        while (true) {
            try {
                Socket clientSocket = serverSocket.accept();
                ServeurClientHandler clientHandler = new ServeurClientHandler(clientSocket, this);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void diffuser(String message) {
        for (ServeurClientHandler client : clients) {
            client.envoyerMessage(message);
        }
    }

    public void mettreAJourEtatJeu(String action, int joueur) {
        // Mettre à jour l'état du jeu en fonction de l'action du joueur
        // Par exemple, déplacer la raquette, mettre à jour le score, etc.
        // Puis diffuser le nouvel état à tous les clients
        diffuser("etatJeu:" + action + ":" + joueur);
    }
}

class ServeurClientHandler implements Runnable {
    private Socket socket;
    private Serveur serveur;
    private BufferedReader in;
    private PrintWriter out;

    public ServeurClientHandler(Socket socket, Serveur serveur) {
        this.socket = socket;
        this.serveur = serveur;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            String message;
            while ((message = in.readLine()) != null) {
                String[] parts = message.split(":");
                if (parts[0].equals("action")) {
                    serveur.mettreAJourEtatJeu(parts[1], Integer.parseInt(parts[2]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void envoyerMessage(String message) {
        out.println(message);
    }
}

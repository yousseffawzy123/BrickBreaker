package org.openjfx;

import java.io.*;
import java.net.*;

public class Client {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public Client(String host, int port) throws IOException {
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    public void envoyerAction(String action, int joueur) {
        out.println("action:" + action + ":" + joueur);
    }

    public String recevoirEtatJeu() throws IOException {
        return in.readLine();
    }

    public void fermer() throws IOException {
        socket.close();
    }
}

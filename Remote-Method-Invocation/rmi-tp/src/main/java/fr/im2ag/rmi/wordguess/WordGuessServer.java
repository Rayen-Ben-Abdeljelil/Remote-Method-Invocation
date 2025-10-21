package fr.im2ag.rmi.wordguess;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class WordGuessServer {
    public static void main(String[] args) throws Exception {
        int port = 1235;
        LocateRegistry.createRegistry(port);
        WordGuess service = new WordGuessImpl();
        Registry registry = LocateRegistry.getRegistry("localhost", port);
        registry.rebind("WordGuessGame", service);
        System.out.println("[WordGuessServer] Service 'WordGuessGame' enregistré sur le port " + port);
        Object lock = new Object();
        synchronized (lock) { lock.wait(); }
    }
}
